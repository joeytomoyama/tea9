package com.example.tea9.practice

import java.util.UUID

const val TEST_DURATION_MS = 60_000L

data class TestResult(
    val token: String,
    val storyId: String,
    val completedAt: Long,
    val characters: Int,
    val mistakes: Int,
    val difficulty: Difficulty = StoryLibrary.find(storyId).difficulty,
    val language: StudyLanguage = difficulty.language,
) {
    fun sameGroup(other: TestResult): Boolean = language == other.language && difficulty == other.difficulty
    val cpm: Int get() = characters // Every recorded attempt is exactly one minute.
}

/** Pure session rules. The caller supplies monotonic time so clocks are testable. */
class TypingSession(
    story: Story,
    startingProgress: StoryProgress = StoryProgress(),
    now: Long = 0,
    visible: Boolean = true,
) {
    var story = story
        private set
    var index = startingProgress.index.coerceIn(0, story.phrases.size)
        private set
    var completedPasses = startingProgress.completedPasses
        private set
    var wordStartedAt = now
        private set
    var browseIndex = index.coerceAtMost(story.phrases.lastIndex)
        private set
    var lookup: LookupTarget? = null
        private set
    var lastBonusTier: RecallTier? = null
        private set
    var passResult: PassResult? = null
        private set
    var result: TestResult? = null
        private set
    var notice: String? = null
        private set
    private var attempt: Attempt? = null
    private var practiceVisible = visible
    private var typingAllowed = true
    private var japanesePass = newJapanesePass(now, startingProgress.pass)

    data class LookupTarget(val index: Int, val character: String)

    private class Attempt(val startingStoryId: String, val difficulty: Difficulty, val language: StudyLanguage) {
        var startedAt: Long? = null
        var skipNextConfirmation = false
        val token = UUID.randomUUID().toString()
        var characters = 0
        var mistakes = 0
    }

    val finished: Boolean get() = index == story.phrases.size
    val timed: Boolean get() = attempt != null
    val savedProgress: StoryProgress get() = StoryProgress(index, completedPasses)
    val progress: Float get() = savedProgress.cumulative(story)
    val passProgress: Float get() = savedProgress.fraction(story)
    fun remaining(now: Long): Long? = attempt?.let {
        val started = it.startedAt
        if (started == null) TEST_DURATION_MS else (TEST_DURATION_MS - (now - started)).coerceAtLeast(0)
    }

    fun progressAt(now: Long): StoryProgress = savedProgress.copy(
        pass = story.phrases.getOrNull(index)?.let { japanesePass?.checkpoint(now, it) },
    )

    fun hintElapsed(now: Long): Long = japanesePass?.hintElapsed(now) ?: (now - wordStartedAt).coerceAtLeast(0)

    fun setPracticeAvailability(now: Long, visible: Boolean, typingAllowed: Boolean = true) {
        practiceVisible = visible
        this.typingAllowed = typingAllowed
        updatePassAvailability(now)
    }

    fun browse(delta: Int, now: Long) {
        if (japanesePass == null || finished) return
        dismissLookup(now)
        browseIndex = (browseIndex + delta.compareTo(0)).coerceIn(0, story.phrases.lastIndex)
    }

    fun openLookup(phraseIndex: Int, character: String, now: Long): Boolean {
        val pass = japanesePass ?: return false
        if (finished || character.codePointCount(0, character.length) != 1) return false
        if (!CharacterLookup.isKanji(character.codePointAt(0))) return false
        if (story.phrases.getOrNull(phraseIndex)?.text?.contains(character) != true) return false
        if (phraseIndex >= index) pass.useLookup(phraseIndex)
        lookup = LookupTarget(phraseIndex, character)
        updatePassAvailability(now)
        return true
    }

    fun dismissLookup(now: Long) {
        if (lookup == null) return
        lookup = null
        updatePassAvailability(now)
    }

    private fun updatePassAvailability(now: Long) {
        val open = practiceVisible && !finished
        japanesePass?.setAvailability(now, open, open && typingAllowed && lookup == null)
    }

    private fun newJapanesePass(now: Long, checkpoint: PassCheckpoint? = null): JapanesePass? =
        if (story.language == StudyLanguage.JAPANESE && !finished) {
            JapanesePass(checkpoint, index, now, practiceVisible)
        } else null

    private fun resetPass(now: Long, checkpoint: PassCheckpoint? = null) {
        lookup = null
        browseIndex = index.coerceAtMost(story.phrases.lastIndex)
        lastBonusTier = null
        passResult = null
        japanesePass = newJapanesePass(now, checkpoint)
        updatePassAvailability(now)
    }

    fun toggle() {
        if (attempt != null) {
            attempt = null
        } else if (!finished) {
            result = null
            attempt = Attempt(story.id, story.difficulty, story.language) // Armed until the first new text insertion or replacement.
        }
        notice = null
    }

    fun inputChanged(now: Long, previous: String, current: String, compositionChanged: Boolean = false) {
        if (previous != current || compositionChanged) noteTypingActivity(now)
        val active = attempt ?: return
        if (active.startedAt != null || !InputNavigation.hasInsertedText(previous, current)) return
        active.startedAt = now
        // Exclude a word partly entered before the countdown actually began.
        active.skipNextConfirmation = previous.isNotEmpty()
    }

    fun noteTypingActivity(now: Long) {
        dismissLookup(now)
        japanesePass?.edit(now)
    }

    fun tick(now: Long, wallTime: Long) {
        val active = attempt ?: return
        val started = active.startedAt ?: return
        if (now - started >= TEST_DURATION_MS) {
            result = TestResult(active.token, active.startingStoryId, wallTime, active.characters, active.mistakes, active.difficulty, active.language)
            attempt = null
        }
    }

    fun accept(now: Long): Boolean {
        if (finished) return false
        if (attempt?.startedAt?.let { now - it >= TEST_DURATION_MS } == true) return false
        attempt?.let {
            if (it.startedAt != null) {
                if (!it.skipNextConfirmation) it.characters += story.language.score(story.phrases[index])
                it.skipNextConfirmation = false
            }
        }
        lastBonusTier = japanesePass?.accept(index, story.phrases[index], now)
        index++
        if (finished) {
            completedPasses++
            passResult = japanesePass?.result(story.id, now)
        }
        browseIndex = index.coerceAtMost(story.phrases.lastIndex)
        lookup = null
        updatePassAvailability(now)
        wordStartedAt = now
        return true
    }

    /** Change reading material without resetting a running/armed minute or its score. */
    fun continueWith(
        next: Story,
        now: Long,
        startingProgress: StoryProgress = StoryProgress(completedPasses = if (next.id == story.id) completedPasses else 0),
    ) {
        require(finished) { "Only completed stories can advance" }
        require(next.language == story.language) { "A timed session cannot mix learning languages" }
        attempt?.let {
            require(next.language == it.language && next.difficulty == it.difficulty) { "A timed session cannot mix test difficulties" }
        }
        story = next
        completedPasses = startingProgress.completedPasses
        index = startingProgress.index.coerceIn(0, next.phrases.size)
        wordStartedAt = now
        notice = null
        resetPass(now, startingProgress.pass)
    }

    fun mistake() { attempt?.takeIf { it.startedAt != null }?.let { it.mistakes++ } }
    fun dismissResult() { result = null }
    fun cancel() { attempt = null; result = null }
    fun restart(now: Long) {
        cancel()
        index = 0
        completedPasses = 0
        wordStartedAt = now
        notice = null
        resetPass(now)
    }
}
