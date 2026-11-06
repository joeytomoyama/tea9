package com.example.tea9

import android.app.Application
import android.os.SystemClock
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tea9.data.Tea9Database
import com.example.tea9.practice.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID

data class PracticeUi(
    val story: Story, val index: Int, val wordElapsed: Long, val remaining: Long?,
    val progress: Float, val finished: Boolean, val notice: String?, val result: TestResult?,
)

class Tea9ViewModel(application: Application) : AndroidViewModel(application) {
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
    var bookmarks by mutableStateOf<Map<String, Int>>(emptyMap())
        private set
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
    var lastRewardTier by mutableStateOf(RecallTier.BEFORE_HIRAGANA)
        private set
    fun consumeRewardFeedback(token: String) { if (rewardFeedback?.token == token) rewardFeedback = null }

    init {
        viewModelScope.launch {
            try {
                val stored = withContext(Dispatchers.IO) { Triple(database.bookmarks(), database.tests(), database.points()) }
                bookmarks = stored.first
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

    private fun now() = SystemClock.elapsedRealtime()
    private fun publish(time: Long = now()) {
        val active = engine ?: return
        session = PracticeUi(active.story, active.index, (time - active.wordStartedAt).coerceAtLeast(0),
            active.remaining(time), active.progress, active.finished, active.notice, active.result)
    }

    private fun saveBookmark(reward: RecallReward? = null) {
        val active = engine ?: return
        val id = active.story.id
        val index = active.index
        bookmarks = bookmarks + (id to index)
        writes.trySend { database.saveProgress(id, index, reward) }
    }

    fun openStory(story: Story) {
        engine?.cancel()
        engine = TypingSession(story, bookmarks[story.id] ?: 0, now())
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
                history = history + result
                writes.trySend { database.saveResult(result) }
            }
        }
        publish()
    }

    fun toggleTimer() {
        if (route != "practice") { timerSelected = !timerSelected; return }
        tick() // The deadline wins over an off tap arriving after the full minute.
        val active = engine ?: return
        if (active.result != null) return
        active.toggle()
        timerSelected = active.timed
        publish()
    }

    fun edit(value: TextFieldValue) {
        tick()
        val active = engine ?: return
        val phrase = active.story.phrases.getOrNull(active.index) ?: return
        if (active.result != null) return
        active.inputChanged(now(), input.text, value.text)
        val decision = InputNavigation.edited(value.text, input.composition != null, value.composition != null, phrase)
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
        if (active.result != null || input.composition != null || input.text.isBlank()) return
        if (TypingRules.matches(input.text, phrase)) accept()
        else { error = true; active.mistake(); publish() }
    }

    private fun accept() {
        val active = engine ?: return
        val wasTimed = active.timed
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
        if (active.finished && !wasTimed) {
            val stories = StoryLibrary.stories
            val next = stories.drop(stories.indexOf(active.story) + 1)
                .firstOrNull { (bookmarks[it.id] ?: 0) < it.phrases.size }
            if (next != null) engine = TypingSession(next, bookmarks[next.id] ?: 0, now())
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

    fun dismissResult() { engine?.dismissResult(); publish() }
    fun chooseTestStory() {
        engine?.cancel()
        timerSelected = true
        route = "stories"
        publish()
    }
    fun retryTest() {
        engine?.dismissResult()
        engine?.toggle()
        timerSelected = engine?.timed == true
        publish()
    }
}
