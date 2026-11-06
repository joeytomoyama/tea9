package com.example.tea9.practice

import org.junit.Assert.*
import org.junit.Test

class RecallRulesTest {
    @Test fun fastTierStopsExactlyWhenTranslationBeginsAndRegularTierAtHiragana() {
        assertNull(RecallRules.tier(-1))
        assertEquals(RecallTier.BEFORE_TRANSLATION, RecallRules.tier(0))
        assertEquals(RecallTier.BEFORE_TRANSLATION, RecallRules.tier(2_999))
        assertEquals(RecallTier.BEFORE_HIRAGANA, RecallRules.tier(3_000))
        assertEquals(RecallTier.BEFORE_HIRAGANA, RecallRules.tier(7_999))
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
