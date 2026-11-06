package com.example.tea9.practice

/** One early confirmation, independent of timed-test scoring. */
data class RecallReward(val token: String, val storyId: String, val phraseIndex: Int, val earnedAt: Long)

enum class RecallTier { BEFORE_TRANSLATION, BEFORE_HIRAGANA }
data class RecallFeedbackEvent(val token: String, val tier: RecallTier)

object RecallRules {
    // Classify at confirmation time, before advancing the word or resetting its clock.
    fun tier(elapsedMs: Long): RecallTier? = when {
        elapsedMs < 0 -> null
        elapsedMs < TypingRules.MEANING_DELAY_MS -> RecallTier.BEFORE_TRANSLATION
        elapsedMs < TypingRules.READING_DELAY_MS -> RecallTier.BEFORE_HIRAGANA
        else -> null
    }
    fun qualifies(elapsedMs: Long): Boolean = tier(elapsedMs) != null
}
