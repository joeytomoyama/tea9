package com.example.tea9.ui

import android.content.Context
import android.media.AudioAttributes
import android.os.Build
import android.os.VibrationAttributes
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.provider.Settings
import android.view.HapticFeedbackConstants
import android.view.View
import com.example.tea9.practice.RecallHapticPattern
import com.example.tea9.practice.RecallTier
import com.example.tea9.practice.recallHapticPattern

/** One deep bump, with OS-tuned heavy feedback when THUD is unavailable. */
@Suppress("DEPRECATION")
internal class RecallHaptics(context: Context) {
    private val resolver = context.contentResolver
    private val vibrator = if (Build.VERSION.SDK_INT >= 31)
        context.getSystemService(VibratorManager::class.java)?.defaultVibrator
        else context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    private val thud = Build.VERSION.SDK_INT >= 31 &&
        vibrator?.areAllPrimitivesSupported(VibrationEffect.Composition.PRIMITIVE_THUD) == true

    fun play(view: View, tier: RecallTier) {
        val motor = vibrator ?: return
        if (!view.isHapticFeedbackEnabled || !motor.hasVibrator() ||
            Settings.System.getInt(resolver, Settings.System.HAPTIC_FEEDBACK_ENABLED, 1) == 0) return
        val pattern = recallHapticPattern(tier, Build.VERSION.SDK_INT, thud)
        if (Build.VERSION.SDK_INT >= 31 &&
            (pattern == RecallHapticPattern.THUD_MEDIUM || pattern == RecallHapticPattern.THUD_STRONG)) {
            vibrate(motor, VibrationEffect.startComposition()
                .addPrimitive(VibrationEffect.Composition.PRIMITIVE_THUD,
                    if (pattern == RecallHapticPattern.THUD_STRONG) 1f else .7f)
                .compose())
        } else if (Build.VERSION.SDK_INT >= 29) {
            // Some motors cannot express a low-frequency THUD. Use Android's heavy
            // impact rather than simulate depth by adding more taps or a long buzz.
            vibrate(motor, VibrationEffect.createPredefined(VibrationEffect.EFFECT_HEAVY_CLICK))
        } else {
            view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
        }
    }

    @androidx.annotation.RequiresApi(26)
    private fun vibrate(motor: Vibrator, effect: VibrationEffect) {
        if (Build.VERSION.SDK_INT >= 33) motor.vibrate(effect,
            VibrationAttributes.Builder().setUsage(VibrationAttributes.USAGE_TOUCH).build())
        else motor.vibrate(effect, AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION).build())
    }

    fun cancel() { vibrator?.cancel() }
}
