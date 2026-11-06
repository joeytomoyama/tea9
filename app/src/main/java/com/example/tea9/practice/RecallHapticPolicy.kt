package com.example.tea9.practice

internal enum class RecallHapticPattern { THUD_MEDIUM, THUD_STRONG, PRESET_HEAVY, NATIVE_HEAVY }

/** Prefer one deep bump. Unsupported motors use their OS-tuned heavy feedback. */
internal fun recallHapticPattern(tier: RecallTier, api: Int, thud: Boolean): RecallHapticPattern = when {
    api >= 31 && thud && tier == RecallTier.BEFORE_TRANSLATION -> RecallHapticPattern.THUD_STRONG
    api >= 31 && thud -> RecallHapticPattern.THUD_MEDIUM
    api >= 29 -> RecallHapticPattern.PRESET_HEAVY
    else -> RecallHapticPattern.NATIVE_HEAVY
}
