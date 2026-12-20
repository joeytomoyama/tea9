package com.example.tea9

import android.app.Application
import android.os.SystemClock
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tea9.data.Tea9Database
import com.example.tea9.practice.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID

data class PracticeUi(
    val story: Story, val index: Int, val wordElapsed: Long, val remaining: Long?,
    val progress: Float, val passProgress: Float, val finished: Boolean, val notice: String?,
    val browseIndex: Int = index,
    val translationVisible: Boolean = wordElapsed >= TypingRules.MEANING_DELAY_MS,
    val readingVisible: Boolean = wordElapsed >= TypingRules.READING_DELAY_MS,
    val lookupIndex: Int? = null,
    val lookupCharacter: String? = null,
    val passResult: PassSummary? = null,
    val hasNextStory: Boolean = false,
)

data class PassSummary(val score: Int, val personalBest: Int, val cpm: Int)

class Tea9ViewModel @JvmOverloads constructor(
    application: Application,
    private val catalogue: List<Story>? = null,
    private val monotonicTime: () -> Long = { SystemClock.elapsedRealtime() },
) : AndroidViewModel(application) {
    private val preferences = application.getSharedPreferences("tea9_settings", android.content.Context.MODE_PRIVATE)
    var language by mutableStateOf(StudyLanguage.entries.firstOrNull {
        it.name == preferences.getString("language", null)
    } ?: StudyLanguage.JAPANESE)
        private set
    private var selectedDifficulties by mutableStateOf(StudyLanguage.entries.associateWith { language ->
        val levels = Difficulty.forLanguage(language)
        val saved = preferences.getString(difficultyKey(language), null)
        levels.firstOrNull { it.name == saved } ?: levels.first()
    })
    val selectedDifficulty: Difficulty get() = selectedDifficulties.getValue(language)

    fun selectDifficulty(difficulty: Difficulty) {
        val language = difficulty.language
        if (selectedDifficulties.getValue(language) == difficulty) return
        selectedDifficulties = selectedDifficulties + (language to difficulty)
        preferences.edit().putString(difficultyKey(language), difficulty.name).apply()
    }

    private fun difficultyKey(language: StudyLanguage) = "difficulty-${language.name}"

    fun historyFor(language: StudyLanguage = this.language): List<TestResult> =
        history.filter { it.language == language }
    fun historyFor(language: StudyLanguage, difficulty: Difficulty): List<TestResult> =
        historyFor(language).filter { it.difficulty == difficulty }
    private fun rememberLanguage(value: StudyLanguage) {
        language = value
        preferences.edit().putString("language", value.name).apply()
    }
    fun selectLanguage(value: StudyLanguage) {
        if (value == language) return
        tick()
        pausePractice(now())
        engine?.cancel()
        engine = null
        session = null
        input = TextFieldValue()
        error = false
        completionToast = null
        viewedResult = null
        if (route == "practice" || route == "result") route = "stories"
        rememberLanguage(value)
    }
    private val database = Tea9Database(application)
    private var engine: TypingSession? = null
    private val recorded = mutableSetOf<String>()
    private var practiceForeground = true
    private var practiceDialogOpen = false
    private var lastCheckpointAt = 0L
    private var passBestScores = emptyMap<String, Int>()
    var route by mutableStateOf("stories")
        private set
    var ready by mutableStateOf(false)
        private set
    var timerSelected by mutableStateOf(false)
        private set
    var storyProgress by mutableStateOf<Map<String, StoryProgress>>(emptyMap())
        private set
    val bookmarks: Map<String, Int> get() = storyProgress.mapValues { it.value.index }
    fun progressFor(story: Story): StoryProgress = storyProgress[story.id] ?: StoryProgress()
    var history by mutableStateOf<List<TestResult>>(emptyList())
        private set
    var session by mutableStateOf<PracticeUi?>(null)
        private set
    var input by mutableStateOf(TextFieldValue())
        private set
    var error by mutableStateOf(false)
        private set
    var storageError by mutableStateOf<String?>(null)
        private set
    var points by mutableLongStateOf(0)
        private set
    // A transient event, consumed by the UI once; never restored or replayed on recreation.
    var rewardFeedback by mutableStateOf<RecallFeedbackEvent?>(null)
        private set
    var lastRewardTier by mutableStateOf(RecallTier.BEFORE_READING)
        private set
    fun consumeRewardFeedback(token: String) { if (rewardFeedback?.token == token) rewardFeedback = null }

    private data class SavedPractice(
        val progress: Map<String, StoryProgress>,
        val history: List<TestResult>,
        val points: Long,
        val passBestScores: Map<String, Int>,
    )

    init {
        viewModelScope.launch {
            try {
                val stored = withContext(storageDispatcher) {
                    SavedPractice(database.progress(), database.tests(), database.points(), database.passBestScores())
                }
                storyProgress = stored.progress
                history = stored.history
                points = stored.points
                passBestScores = stored.passBestScores
                ready = true
            } catch (_: Exception) {
                storageError = "Could not open saved progress. Please reopen tea9."
            }
        }
    }

    /** Wait for queued persistence before another model reloads the same local state. */
    suspend fun awaitSaved() = withContext(storageDispatcher) {}

    private fun writeSaved(write: () -> Unit) {
        storageScope.launch {
            try { write() }
            catch (_: Exception) {
                withContext(Dispatchers.Main) { storageError = "Changes could not be saved on this device." }
            }
        }
    }

    override fun onCleared() {
        storageScope.launch { database.close() }
        super.onCleared()
    }

    var completionToast by mutableStateOf<TestCompletion?>(null)
        private set
    var viewedResult by mutableStateOf<TestResult?>(null)
        private set
    fun consumeCompletionToast(token: String) {
        if (completionToast?.result?.token == token) completionToast = null
    }
    fun showResult(result: TestResult) {
        val time = now()
        tick(time)
        pausePractice(time)
        // Viewing results is an explicit navigation action. Preserve the current draft.
        engine?.cancel()
        timerSelected = false
        viewedResult = result
        route = "result"
        publish()
    }

    private fun now() = monotonicTime()
    private fun publish(time: Long = now()) {
        val active = engine ?: return
        val elapsed = active.hintElapsed(time)
        val phrase = active.story.phrases.getOrNull(active.index)
        val japanese = active.story.language == StudyLanguage.JAPANESE
        val meaningDelay = if (japanese && phrase != null) RecallRules.meaningDelay(phrase) else TypingRules.MEANING_DELAY_MS
        val readingDelay = if (japanese && phrase != null) RecallRules.readingDelay(phrase) else TypingRules.READING_DELAY_MS
        session = PracticeUi(
            active.story, active.index, elapsed, active.remaining(time),
            active.progress, active.passProgress, active.finished, active.notice,
            browseIndex = active.browseIndex,
            translationVisible = phrase != null && elapsed >= meaningDelay,
            readingVisible = phrase != null && elapsed >= readingDelay,
            lookupIndex = active.lookup?.index,
            lookupCharacter = active.lookup?.character,
            passResult = active.passResult?.let {
                PassSummary(it.score, passBestScores[it.storyId] ?: it.score, it.cpm)
            },
            hasNextStory = japanese && active.finished && followingStories(active.story).isNotEmpty(),
        )
    }

    private fun saveBookmark(time: Long, reward: RecallReward? = null, result: PassResult? = null) {
        val active = engine ?: return
        val id = active.story.id
        val progress = active.progressAt(time)
        lastCheckpointAt = time
        if (progress == storyProgress[id] && reward == null && result == null) return
        storyProgress = storyProgress + (id to progress)
        writeSaved {
            if (result != null) database.savePassResult(result, progress)
            else database.saveProgress(id, progress, reward)
        }
    }

    private fun checkpointPass(time: Long) {
        val active = engine ?: return
        if (active.story.language == StudyLanguage.JAPANESE && !active.finished) saveBookmark(time)
    }

    private fun updatePracticeAvailability(time: Long) {
        engine?.setPracticeAvailability(time, practiceForeground && route == "practice", !practiceDialogOpen)
    }

    private fun pausePractice(time: Long) {
        if (route != "practice") return
        engine?.setPracticeAvailability(time, visible = false)
        engine?.dismissLookup(time)
        practiceDialogOpen = false
        checkpointPass(time)
    }

    fun setPracticeForeground(foreground: Boolean) {
        if (practiceForeground == foreground) return
        val time = now()
        practiceForeground = foreground
        updatePracticeAvailability(time)
        if (!foreground && route == "practice") checkpointPass(time)
        tick(time)
    }

    fun setPracticeDialogOpen(open: Boolean) {
        if (practiceDialogOpen == open) return
        val time = now()
        practiceDialogOpen = open
        updatePracticeAvailability(time)
        if (route == "practice") checkpointPass(time)
        publish(time)
    }

    fun openStory(story: Story) {
        val time = now()
        pausePractice(time)
        rememberLanguage(story.language)
        engine?.cancel()
        val saved = progressFor(story)
        val index = if (saved.index >= story.phrases.size) 0 else saved.index
        val active = TypingSession(story, index, time, saved.completedPasses, saved.pass, practiceForeground)
        engine = active
        input = TextFieldValue()
        error = false
        route = "practice"
        if (timerSelected) active.toggle()
        checkpointPass(time)
        publish(time)
    }

    fun tick() = tick(now())

    private fun tick(time: Long) {
        val active = engine ?: return
        active.tick(time, System.currentTimeMillis())
        active.result?.let { result ->
            timerSelected = false
            if (recorded.add(result.token)) {
                completionToast = TestCompletion.from(result, history)
                history = history + result
                writeSaved { database.saveResult(result) }
            }
            active.dismissResult() // A completed minute must never gate further input.
        }
        if (practiceForeground && route == "practice" && time - lastCheckpointAt >= CHECKPOINT_INTERVAL_MS) {
            checkpointPass(time)
        }
        publish(time)
    }

    fun toggleTimer() {
        if (route != "practice") { timerSelected = !timerSelected; return }
        val wasTimed = engine?.timed == true
        tick() // Finishing the old minute must not accidentally arm a new one on an off tap.
        val active = engine ?: return
        if (wasTimed && !active.timed) return
        active.toggle()
        timerSelected = active.timed
        publish()
    }

    fun edit(value: TextFieldValue) {
        val time = now()
        tick(time)
        val active = engine ?: return
        val phrase = active.story.phrases.getOrNull(active.index) ?: return
        val compositionChanged = input.composition != value.composition
        val changed = input.text != value.text || compositionChanged
        active.inputChanged(time, input.text, value.text, compositionChanged)
        val decision = InputNavigation.edited(value.text, input.composition != null, value.composition != null, phrase, active.story.language)
        input = value
        error = false
        when (decision) {
            InputNavigation.Result.ACCEPTED -> accept(time)
            InputNavigation.Result.INCORRECT -> { error = true; active.mistake(); publish(time) }
            InputNavigation.Result.EDITING -> Unit
        }
        if (changed && decision != InputNavigation.Result.ACCEPTED) checkpointPass(time)
    }

    fun submit() {
        val time = now()
        tick(time)
        val active = engine ?: return
        val phrase = active.story.phrases.getOrNull(active.index) ?: return
        if (input.composition != null || input.text.isBlank()) return
        if (TypingRules.matches(input.text, phrase, active.story.language)) accept(time)
        else { error = true; active.mistake(); publish(time) }
    }

    private fun accept(acceptedAt: Long) {
        val active = engine ?: return
        val japanese = active.story.language == StudyLanguage.JAPANESE
        val phraseIndex = active.index
        val mandarinTier = if (japanese) null else RecallRules.tier(active.hintElapsed(acceptedAt))
        if (!active.accept(acceptedAt)) return
        val tier = mandarinTier ?: when (active.lastBonus) {
            2 -> RecallTier.BEFORE_TRANSLATION
            1 -> RecallTier.BEFORE_READING
            else -> null
        }
        val reward = tier?.let {
            val token = UUID.randomUUID().toString()
            lastRewardTier = tier
            rewardFeedback = RecallFeedbackEvent(token, tier)
            if (japanese) null else RecallReward(token, active.story.id, phraseIndex, System.currentTimeMillis())
        }
        if (reward != null) points++
        val result = active.passResult
        if (result != null) {
            points += result.score
            passBestScores = passBestScores + (result.storyId to maxOf(passBestScores[result.storyId] ?: 0, result.score))
        }
        input = TextFieldValue()
        error = false
        saveBookmark(acceptedAt, reward, result)
        if (active.finished && (active.timed || !japanese)) advanceAutomatically(active, acceptedAt)
        if (!active.timed) timerSelected = false
        publish(acceptedAt)
    }

    private fun storiesFor(story: Story) =
        catalogue?.filter { it.language == story.language } ?: StoryLibrary.forLanguage(story.language)

    private fun followingStories(story: Story): List<Story> = storiesFor(story).let { stories ->
        stories.drop(stories.indexOfFirst { it.id == story.id } + 1)
    }

    private fun advanceAutomatically(active: TypingSession, time: Long) {
        val stories = storiesFor(active.story).filter { !active.timed || it.difficulty == active.story.difficulty }
        val storyIndex = stories.indexOfFirst { it.id == active.story.id }
        val following = stories.drop(storyIndex + 1)
        val candidates = if (active.timed) following + stories.take(storyIndex + 1) else following
        val next = candidates.firstOrNull { progressFor(it).index < it.phrases.size }
            ?: (candidates.firstOrNull() ?: active.story).takeIf { active.timed }
            ?: return
        val saved = progressFor(next)
        val index = if (saved.index < next.phrases.size) saved.index else 0
        active.continueWith(next, index, time, saved.completedPasses, saved.pass)
        saveBookmark(time)
    }

    fun replayPass() {
        val active = engine ?: return
        if (active.finished && active.story.language == StudyLanguage.JAPANESE) openStory(active.story)
    }

    fun nextStory() {
        val active = engine ?: return
        if (active.finished && active.story.language == StudyLanguage.JAPANESE) {
            followingStories(active.story).firstOrNull()?.let(::openStory)
        }
    }

    fun browse(delta: Int) {
        if (route != "practice") return
        val time = now()
        engine?.browse(delta, time)
        publish(time)
    }

    fun openLookup(index: Int, character: String) {
        if (route != "practice") return
        val time = now()
        if (engine?.openLookup(index, character, time) == true) {
            checkpointPass(time)
            publish(time)
        }
    }

    fun dismissLookup() {
        val time = now()
        engine?.dismissLookup(time)
        publish(time)
    }

    fun restart() {
        val time = now()
        tick(time)
        engine?.restart(time)
        timerSelected = false
        input = TextFieldValue()
        error = false
        saveBookmark(time)
        publish(time)
    }

    fun back() {
        if (route == "practice" && engine?.lookup != null) {
            dismissLookup()
            return
        }
        val time = now()
        tick(time)
        pausePractice(time)
        engine?.cancel()
        timerSelected = false
        route = "stories"
        input = TextFieldValue()
        publish(time)
    }

    fun profile() {
        val time = now()
        tick(time)
        pausePractice(time)
        engine?.cancel()
        timerSelected = false
        route = "profile"
        publish(time)
    }

    fun dismissResult() {
        val time = now()
        viewedResult = null
        route = "practice"
        updatePracticeAvailability(time)
        publish(time)
    }
    fun chooseTestStory() {
        val time = now()
        pausePractice(time)
        engine?.cancel()
        timerSelected = true
        route = "stories"
        publish(time)
    }
    fun retryTest() {
        val time = now()
        viewedResult = null
        route = "practice"
        engine?.cancel()
        updatePracticeAvailability(time)
        engine?.takeIf { it.finished }?.let { active ->
            active.continueWith(active.story, 0, time, active.completedPasses)
            saveBookmark(time)
        }
        engine?.toggle()
        timerSelected = engine?.timed == true
        publish(time)
    }

    private companion object {
        const val CHECKPOINT_INTERVAL_MS = 1_000L

        // A stopped activity can drain its final checkpoint before a fresh model loads it.
        val storageDispatcher = Dispatchers.IO.limitedParallelism(1)
        val storageScope = CoroutineScope(storageDispatcher)
    }
}
