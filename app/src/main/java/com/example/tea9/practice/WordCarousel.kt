package com.example.tea9.practice

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Fixed center and equally sized neighbor slots, including empty story boundaries. */
@Composable
fun WordCarousel(story: Story, currentIndex: Int, wordElapsedMs: Long, modifier: Modifier = Modifier) {
    Card(modifier.fillMaxWidth()) {
        BoxWithConstraints(
            Modifier.fillMaxWidth().height(160.dp).padding(16.dp)
                .clipToBounds().testTag("wordCarousel")
        ) {
            val fontScale = LocalDensity.current.fontScale
            val centerWidth = maxWidth * 0.52f
            val sideWidth = (maxWidth - centerWidth - 16.dp) / 2
            val step = (centerWidth + sideWidth) / 2 + 8.dp
            // Keep one extra word on either side outside the clipped viewport so
            // keyed words can slide into/out of the visible neighbor slots.
            val visibleRange = (currentIndex - 2).coerceAtLeast(0)..
                (currentIndex + 2).coerceAtMost(story.phrases.lastIndex)
            for (index in visibleRange) key(index) {
                val word = story.phrases[index]
                val active = index == currentIndex
                val width by animateDpAsState(
                    if (active) centerWidth else sideWidth, tween(280), label = "word width"
                )
                val targetWidth = if (active) centerWidth else sideWidth
                val x by animateDpAsState(
                    maxWidth / 2 + step * (index - currentIndex) - targetWidth / 2,
                    tween(280), label = "word position"
                )
                // Keep the written words in their own slots; hints use the full card below.
                val currentSize = minOf(30f, centerWidth.value / word.text.length / fontScale)
                val size by animateFloatAsState(if (active) currentSize else 18f, tween(280), label = "word size")
                val opacity by animateFloatAsState(if (active) 1f else 0.5f, tween(280), label = "word emphasis")
                val role = when (index) {
                    currentIndex - 1 -> "previousWord"
                    currentIndex -> "currentWord"
                    currentIndex + 1 -> "nextWord"
                    else -> null
                }
                Column(
                    Modifier.offset { IntOffset(x.roundToPx(), 0) }.width(width).fillMaxHeight().then(
                        if (role == null) Modifier.clearAndSetSemantics {} else Modifier.testTag(role).semantics(mergeDescendants = true) {}
                    ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        word.text,
                        Modifier.fillMaxWidth().height(40.dp).alpha(opacity),
                        fontSize = size.sp, lineHeight = 40.sp, letterSpacing = 0.sp,
                        textAlign = TextAlign.Center, maxLines = 1,
                        overflow = if (index < currentIndex) TextOverflow.StartEllipsis else TextOverflow.Ellipsis,
                        color = if (active) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            // Hints are independent of the three written-word slots. Only truncate
            // when a hint exceeds the full available width inside the card padding.
            val current = story.phrases[currentIndex]
            TimedHint(current.meaning, wordElapsedMs >= TypingRules.MEANING_DELAY_MS, false,
                Modifier.align(Alignment.TopCenter).offset(y = 8.dp))
            TimedHint(current.reading, wordElapsedMs >= TypingRules.READING_DELAY_MS, true,
                Modifier.align(Alignment.BottomCenter).offset(y = (-8).dp))
        }
    }
}

@Composable
private fun TimedHint(value: String, revealed: Boolean, reading: Boolean, modifier: Modifier) {
    val opacity by animateFloatAsState(if (revealed) 1f else 0f, tween(1_000), label = "hint reveal")
    Text(
        if (revealed) value else "",
        modifier.fillMaxWidth().height(28.dp).alpha(opacity)
            .testTag(if (reading) "readingHint" else "meaningHint"),
        fontSize = if (reading) 16.sp else 14.sp, lineHeight = 28.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center, maxLines = 1, overflow = TextOverflow.Ellipsis
    )
}
