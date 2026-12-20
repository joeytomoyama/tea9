package com.example.tea9.practice

import java.text.Normalizer

/** One early confirmation, independent of timed-test scoring. */
data class RecallReward(val token: String, val storyId: String, val phraseIndex: Int, val earnedAt: Long)

enum class RecallTier { BEFORE_TRANSLATION, BEFORE_READING }
data class RecallFeedbackEvent(val token: String, val tier: RecallTier)

object RecallRules {
    // Classify at confirmation time, before advancing the word or resetting its clock.
    fun tier(elapsedMs: Long): RecallTier? = when {
        elapsedMs < 0 -> null
        elapsedMs < TypingRules.MEANING_DELAY_MS -> RecallTier.BEFORE_TRANSLATION
        elapsedMs < TypingRules.READING_DELAY_MS -> RecallTier.BEFORE_READING
        else -> null
    }
    fun qualifies(elapsedMs: Long): Boolean = tier(elapsedMs) != null

    fun kanaCount(phrase: StoryPhrase): Int =
        Normalizer.normalize(phrase.reading, Normalizer.Form.NFC).count {
            it == 'ー' || (it.isLetter() && Character.UnicodeScript.of(it.code) in kanaScripts)
        }

    // Round up to the first whole millisecond on or after the proportional deadline.
    fun meaningDelay(phrase: StoryPhrase): Long = (TypingRules.MEANING_DELAY_MS * kanaCount(phrase) + 2) / 3
    fun readingDelay(phrase: StoryPhrase): Long = (TypingRules.READING_DELAY_MS * kanaCount(phrase) + 2) / 3

    fun japaneseBonus(elapsedMs: Long, phrase: StoryPhrase, lookupUsed: Boolean = false): Int = when {
        elapsedMs < 0 || elapsedMs >= readingDelay(phrase) -> 0
        lookupUsed || elapsedMs >= meaningDelay(phrase) -> 1
        else -> 2
    }

    private val kanaScripts = setOf(Character.UnicodeScript.HIRAGANA, Character.UnicodeScript.KATAKANA)
}
