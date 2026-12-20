package com.example.tea9.practice

import org.junit.Assert.*
import org.junit.Test

class RecallRulesTest {
    @Test fun japaneseChunkBonusesEndAtKanaScaledHintBoundaries() {
        val short = StoryPhrase("雨。", "あめ。", "rain")
        val long = StoryPhrase("抱えた", "かかえた", "held")

        fun chunkBonus(elapsed: Long, phrase: StoryPhrase) =
            RecallRules.japaneseBonusTier(elapsed, phrase, lookupUsed = false)?.japaneseChunkBonus ?: 0

        assertEquals(2, chunkBonus(1_999, short))
        assertEquals(1, chunkBonus(2_000, short))
        assertEquals(1, chunkBonus(5_333, short))
        assertEquals(0, chunkBonus(5_334, short))
        assertEquals(2, chunkBonus(3_999, long))
        assertEquals(1, chunkBonus(4_000, long))
        assertEquals(1, chunkBonus(10_666, long))
        assertEquals(0, chunkBonus(10_667, long))
    }

    @Test fun fastTierStopsExactlyWhenTranslationBeginsAndRegularTierAtHiragana() {
        assertNull(RecallRules.tier(-1))
        assertEquals(RecallTier.BEFORE_TRANSLATION, RecallRules.tier(0))
        assertEquals(RecallTier.BEFORE_TRANSLATION, RecallRules.tier(2_999))
        assertEquals(RecallTier.BEFORE_READING, RecallRules.tier(3_000))
        assertEquals(RecallTier.BEFORE_READING, RecallRules.tier(7_999))
        assertNull(RecallRules.tier(8_000))
    }

    @Test fun onlyConfirmationsBeforeTheHiraganaBoundaryQualify() {
        assertFalse(RecallRules.qualifies(-1))
        assertTrue(RecallRules.qualifies(0))
        assertTrue(RecallRules.qualifies(7_999))
        assertFalse(RecallRules.qualifies(8_000))
        assertFalse(RecallRules.qualifies(8_001))
    }
}
