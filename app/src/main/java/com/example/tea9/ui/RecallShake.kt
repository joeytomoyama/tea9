package com.example.tea9.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.example.tea9.practice.RecallTier
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

/** One shared reward response for the carousel and badge; never delays input. */
internal class RecallMotion {
    val impulse = Animatable(0f)
    val label = Animatable(0f)

    suspend fun play(tier: RecallTier) = coroutineScope {
        launch {
            // A short upward hop, with one soft squash on landing. Retain position
            // and velocity on rapid rewards; Compose honors system duration scale.
            val kick = if (tier == RecallTier.BEFORE_TRANSLATION) 75f else 50f
            impulse.animateTo(0f,
                spring(dampingRatio = .58f, stiffness = 1_200f, visibilityThreshold = .001f),
                initialVelocity = (impulse.velocity.coerceAtLeast(0f) + kick).coerceAtMost(120f))
        }
        launch {
            label.snapTo(1f)
            label.animateTo(0f, tween(240, easing = LinearOutSlowInEasing))
        }
    }
}

/** Transform only: the carousel's layout, text field and page never shift. */
internal fun Modifier.recallResponse(motion: RecallMotion): Modifier = graphicsLayer {
    val kick = motion.impulse.value
    // Stretch slightly in flight, then squash very gently on the spring's landing.
    scaleX = 1f - .015f * kick
    scaleY = 1f + .03f * kick
    translationY = -8.dp.toPx() * kick
}
