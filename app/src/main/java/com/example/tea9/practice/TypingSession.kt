package com.example.tea9.practice

import java.util.UUID

const val TEST_DURATION_MS = 60_000L

data class TestResult(
    val token: String,
    val storyId: String,
    val completedAt: Long,
    val characters: Int,
    val mistakes: Int,
) {
    val cpm: Int get() = characters // Every recorded attempt is exactly one minute.
}

/** Pure session rules. The caller supplies monotonic time so clocks are testable. */
class TypingSession(val story: Story, initialIndex: Int = 0, now: Long = 0) {
    var index = initialIndex.coerceIn(0, story.phrases.size)
        private set
    var wordStartedAt = now
        private set
    var result: TestResult? = null
        private set
    var notice: String? = null
        private set
    private var attempt: Attempt? = null

    private class Attempt {
        var startedAt: Long? = null
        var firstEligibleIndex: Int? = null
        val token = UUID.randomUUID().toString()
        var characters = 0
        var mistakes = 0
    }

    val finished: Boolean get() = index == story.phrases.size
    val timed: Boolean get() = attempt != null
    val progress: Float get() = story.phrases.take(index).sumOf { it.text.length }.toFloat() / story.text.length
    fun remaining(now: Long): Long? = attempt?.let {
        val started = it.startedAt
        if (started == null) TEST_DURATION_MS else (TEST_DURATION_MS - (now - started)).coerceAtLeast(0)
    }

    fun toggle() {
        if (attempt != null) {
            attempt = null
        } else if (!finished && result == null) {
            attempt = Attempt() // Armed until the first new text insertion or replacement.
        }
        notice = null
    }

    fun inputChanged(now: Long, previous: String, current: String) {
        val active = attempt ?: return
        if (active.startedAt != null || !InputNavigation.hasInsertedText(previous, current)) return
        active.startedAt = now
        // Exclude a word partly entered before the countdown actually began.
        active.firstEligibleIndex = index + if (previous.isNotEmpty()) 1 else 0
    }

    fun tick(now: Long, wallTime: Long) {
        val active = attempt ?: return
        val started = active.startedAt ?: return
        if (now - started >= TEST_DURATION_MS) {
            result = TestResult(active.token, story.id, wallTime, active.characters, active.mistakes)
            attempt = null
        }
    }

    fun accept(now: Long): Boolean {
        if (finished || result != null) return false
        if (attempt?.startedAt?.let { now - it >= TEST_DURATION_MS } == true) return false
        attempt?.let {
            if (it.firstEligibleIndex?.let { first -> index >= first } == true) {
                it.characters += story.phrases[index].reading.count { char -> char.isLetter() }
            }
        }
        index++
        wordStartedAt = now
        if (finished && attempt != null) {
            attempt = null
            notice = "Test not saved: the story ended before the minute was up."
        }
        return true
    }

    fun mistake() { attempt?.takeIf { it.startedAt != null }?.let { it.mistakes++ } }
    fun dismissResult() { result = null }
    fun cancel() { attempt = null; result = null }
    fun restart(now: Long) {
        cancel()
        index = 0
        wordStartedAt = now
        notice = null
    }
}
