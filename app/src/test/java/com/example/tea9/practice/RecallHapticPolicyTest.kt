package com.example.tea9.practice

import org.junit.Assert.assertEquals
import org.junit.Test

class RecallHapticPolicyTest {
    @Test fun thudMotorsGiveBothRewardsOneBumpWithDifferentStrengths() {
        assertEquals(RecallHapticPattern.THUD_STRONG,
            recallHapticPattern(RecallTier.BEFORE_TRANSLATION, 33, thud = true))
        assertEquals(RecallHapticPattern.THUD_MEDIUM,
            recallHapticPattern(RecallTier.BEFORE_HIRAGANA, 33, thud = true))
    }

    @Test fun fallbackPolicyCoversOldAndNewApisWithoutAssumingBrandCapabilities() {
        for (api in listOf(24, 28, 29, 30, 31, 33, 37)) {
            for (tier in RecallTier.entries) {
                assertEquals(if (api >= 29) RecallHapticPattern.PRESET_HEAVY else RecallHapticPattern.NATIVE_HEAVY,
                    recallHapticPattern(tier, api, thud = false))
            }
        }
    }

    @Test fun thudFlagCannotEnableUnsupportedApis() {
        for (api in listOf(24, 28, 29, 30)) {
            assertEquals(if (api >= 29) RecallHapticPattern.PRESET_HEAVY else RecallHapticPattern.NATIVE_HEAVY,
                recallHapticPattern(RecallTier.BEFORE_TRANSLATION, api, thud = true))
        }
    }
}
