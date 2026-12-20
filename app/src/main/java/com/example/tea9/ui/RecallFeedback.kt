package com.example.tea9.ui

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.SoundPool
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.tea9.R
import com.example.tea9.Tea9ViewModel
import com.example.tea9.practice.RecallTier
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

/** Media attributes deliberately keep rewards on the music/media volume slider. */
internal fun recallAudioAttributes(): AudioAttributes = AudioAttributes.Builder()
    .setUsage(AudioAttributes.USAGE_MEDIA)
    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()

internal class RecallSound(context: Context) {
    private val audio = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private val loaded = java.util.concurrent.ConcurrentHashMap.newKeySet<Int>()
    private val pool = SoundPool.Builder().setMaxStreams(2)
        .setAudioAttributes(recallAudioAttributes()).build()
    private val sounds: Map<RecallTier, Int>
    init {
        pool.setOnLoadCompleteListener { _, id, status -> if (status == 0) loaded.add(id) }
        sounds = mapOf(
            RecallTier.BEFORE_TRANSLATION to pool.load(context, R.raw.recall_fast, 1),
            RecallTier.BEFORE_READING to pool.load(context, R.raw.recall_success, 1),
        )
    }
    fun play(tier: RecallTier) {
        val id = sounds.getValue(tier)
        // Explicit guard as well as media routing: muted media must always stay silent.
        if (id in loaded && audio.getStreamVolume(AudioManager.STREAM_MUSIC) > 0) {
            pool.play(id, .45f, .45f, 1, 0, 1f)
        }
    }
    fun close() { pool.release() }
}

@Composable
internal fun rememberRecallFeedback(model: Tea9ViewModel): RecallMotion {
    val motion = remember { RecallMotion() }
    val context = LocalContext.current
    val view = LocalView.current
    val sound = remember(context) { RecallSound(context) }
    val haptics = remember(context) { RecallHaptics(context) }
    DisposableEffect(sound, haptics) { onDispose { sound.close(); haptics.cancel() } }
    LaunchedEffect(model.rewardFeedback?.token) {
        val event = model.rewardFeedback ?: return@LaunchedEffect
        coroutineScope {
            launch { motion.play(event.tier) }
            sound.play(event.tier)
            haptics.play(view, event.tier)
        }
        model.consumeRewardFeedback(event.token)
    }
    return motion
}

@Composable
internal fun RecallPoints(points: Long, motion: RecallMotion? = null) {
    Box(contentAlignment = Alignment.Center) {
        Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.testTag("recallPoints").semantics { contentDescription = "Recall points: $points" }
                .graphicsLayer {
                    scaleX = 1f + .06f * (motion?.impulse?.value ?: 0f)
                    scaleY = scaleX
                }) {
            Text("★ $points", Modifier.padding(horizontal = 10.dp, vertical = 6.dp), style = MaterialTheme.typography.labelLarge)
        }
        // Keep frame-by-frame animation reads in the draw phase, not composition/layout.
        Text("+1", Modifier.align(Alignment.TopEnd).graphicsLayer {
            val fade = motion?.label?.value ?: 0f
            alpha = fade
            translationY = -12.dp.toPx() * (1f - fade)
        }.clearAndSetSemantics {},
            color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge)
    }
}
