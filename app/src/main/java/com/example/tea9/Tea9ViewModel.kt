package com.example.tea9

import android.app.Application
import android.os.SystemClock
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tea9.data.Tea9Database
import com.example.tea9.practice.*
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID

data class PracticeUi(
    val story: Story, val index: Int, val wordElapsed: Long, val remaining: Long?,
    val progress: Float, val passProgress: Float, val finished: Boolean, val notice: String?,
)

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
    private val writes = Channel<() -> Unit>(Channel.UNLIMITED)
    private var engine: TypingSession? = null
    private val recorded = mutableSetOf<String>()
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

    init {
        viewModelScope.launch {
            try {
                val stored = withContext(Dispatchers.IO) { Triple(database.progress(), database.tests(), database.points()) }
                storyProgress = stored.first
                history = stored.second
                points = stored.third
                ready = true
            } catch (_: Exception) {
                storageError = "Could not open saved progress. Please reopen tea9."
            }
            // One ordered writer prevents a rapid restart from restoring an older bookmark.
            for (write in writes) {
                try { withContext(Dispatchers.IO) { write() } }
                catch (_: Exception) { storageError = "Changes could not be saved on this device." }
            }
        }
    }

    /** Wait for queued persistence before another model reloads the same local state. */
    suspend fun awaitSaved() {
        val saved = CompletableDeferred<Unit>()
        writes.send { saved.complete(Unit) }
        saved.await()
    }

    var completionToast by mutableStateOf<TestCompletion?>(null)
        private set
    var viewedResult by mutableStateOf<TestResult?>(null)
        private set
    fun consumeCompletionToast(token: String) {
        if (completionToast?.result?.token == token) completionToast = null
    }
    fun showResult(result: TestResult) {
        tick()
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
        session = PracticeUi(active.story, active.index, (time - active.wordStartedAt).coerceAtLeast(0),
            active.remaining(time), active.progress, active.passProgress, active.finished, active.notice)
    }

    private fun saveBookmark(reward: RecallReward? = null) {
        val active = engine ?: return
        val id = active.story.id
        val index = active.index
        val progress = active.savedProgress
        storyProgress = storyProgress + (id to progress)
        writes.trySend { database.saveProgress(id, index, reward, progress.completedPasses) }
    }

    fun openStory(story: Story) {
        rememberLanguage(story.language)
        engine?.cancel()
        val saved = progressFor(story)
        engine = TypingSession(story, if (saved.index >= story.phrases.size) 0 else saved.index, now(), saved.completedPasses)
        input = TextFieldValue()
        error = false
        route = "practice"
        if (timerSelected) engine!!.toggle()
        publish()
    }

    fun tick() {
        val active = engine ?: return
        active.tick(now(), System.currentTimeMillis())
        active.result?.let { result ->
            timerSelected = false
            if (recorded.add(result.token)) {
                completionToast = TestCompletion.from(result, history)
                history = history + result
                writes.trySend { database.saveResult(result) }
            }
            active.dismissResult() // A completed minute must never gate further input.
        }
        publish()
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
        tick()
        val active = engine ?: return
        val phrase = active.story.phrases.getOrNull(active.index) ?: return
        active.inputChanged(now(), input.text, value.text)
        val decision = InputNavigation.edited(value.text, input.composition != null, value.composition != null, phrase, active.story.language)
        input = value
        error = false
        when (decision) {
            InputNavigation.Result.ACCEPTED -> accept()
            InputNavigation.Result.INCORRECT -> { error = true; active.mistake(); publish() }
            InputNavigation.Result.EDITING -> Unit
        }
    }

    fun submit() {
        tick()
        val active = engine ?: return
        val phrase = active.story.phrases.getOrNull(active.index) ?: return
        if (input.composition != null || input.text.isBlank()) return
        if (TypingRules.matches(input.text, phrase, active.story.language)) accept()
        else { error = true; active.mistake(); publish() }
    }

    private fun accept() {
        val active = engine ?: return
        val acceptedAt = now()
        val phraseIndex = active.index
        val tier = RecallRules.tier(acceptedAt - active.wordStartedAt)
        if (!active.accept(acceptedAt)) return
        val reward = if (tier != null) RecallReward(UUID.randomUUID().toString(), active.story.id,
            phraseIndex, System.currentTimeMillis()) else null
        if (reward != null && tier != null) {
            lastRewardTier = tier
            points++
            rewardFeedback = RecallFeedbackEvent(reward.token, tier)
        }
        input = TextFieldValue()
        error = false
        saveBookmark(reward)
        if (active.finished) {
            val stories = (catalogue ?: StoryLibrary.forLanguage(active.story.language)).filter { !active.timed || it.difficulty == active.story.difficulty }
            val storyIndex = stories.indexOfFirst { it.id == active.story.id }
            val following = stories.drop(storyIndex + 1)
            val candidates = if (active.timed) following + stories.take(storyIndex + 1) else following
            val next = candidates.firstOrNull { progressFor(it).index < it.phrases.size }
                ?: if (active.timed) candidates.firstOrNull() else null
            if (next != null) {
                val saved = progressFor(next)
                active.continueWith(next, if (saved.index < next.phrases.size) saved.index else 0, acceptedAt, saved.completedPasses)
                saveBookmark()
            }
        }
        if (!active.timed) timerSelected = false
        publish()
    }

    fun restart() {
        tick()
        engine?.restart(now())
        timerSelected = false
        input = TextFieldValue()
        error = false
        saveBookmark()
        publish()
    }

    fun back() {
        tick()
        engine?.cancel()
        timerSelected = false
        route = "stories"
        input = TextFieldValue()
        publish()
    }

    fun profile() {
        tick()
        engine?.cancel()
        timerSelected = false
        route = "profile"
        publish()
    }

    fun dismissResult() { viewedResult = null; route = "practice"; publish() }
    fun chooseTestStory() {
        engine?.cancel()
        timerSelected = true
        route = "stories"
        publish()
    }
    fun retryTest() {
        viewedResult = null
        route = "practice"
        engine?.cancel()
        engine?.takeIf { it.finished }?.let { active ->
            active.continueWith(active.story, 0, now(), active.completedPasses)
            saveBookmark()
        }
        engine?.toggle()
        timerSelected = engine?.timed == true
        publish()
    }
}
