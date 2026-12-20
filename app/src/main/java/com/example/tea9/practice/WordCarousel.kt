package com.example.tea9.practice

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Fixed center and equally sized neighbor slots, including empty story boundaries. */
@Composable
fun WordCarousel(
    story: Story,
    currentIndex: Int,
    translationVisible: Boolean,
    readingVisible: Boolean,
    modifier: Modifier = Modifier,
    onBrowse: ((Int) -> Unit)? = null,
    onKanji: ((Int, String, Float) -> Unit)? = null,
) {
    val browse by rememberUpdatedState(onBrowse)
    val onKanjiClick by rememberUpdatedState(onKanji)
    val anchor = remember(story.id) { WordPosition() }
    val swipes = if (onBrowse == null) Modifier else Modifier
        .pointerInput(story.id) {
            var distance = 0f
            detectHorizontalDragGestures(
                onDragStart = { distance = 0f },
                onDragEnd = { if (distance != 0f) browse?.invoke(if (distance < 0f) 1 else -1) },
                onHorizontalDrag = { _, amount -> distance += amount },
            )
        }
        .semantics {
            customActions = buildList {
                if (currentIndex > 0) add(CustomAccessibilityAction("Previous chunk") { onBrowse(-1); true })
                if (currentIndex < story.phrases.lastIndex) add(CustomAccessibilityAction("Next chunk") { onBrowse(1); true })
            }
        }
    Card(modifier.fillMaxWidth().onGloballyPositioned { anchor.coordinates = it }.then(swipes)) {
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
                    val position = if (role != null && onKanji != null) remember { WordPosition() } else null
                    val content = remember(word.text, position) {
                        buildAnnotatedString {
                            append(word.text)
                            if (position == null) return@buildAnnotatedString
                            var start = 0
                            while (start < word.text.length) {
                                val codePoint = word.text.codePointAt(start)
                                val end = start + Character.charCount(codePoint)
                                if (CharacterLookup.isKanji(codePoint)) {
                                    val character = word.text.substring(start, end)
                                    val offset = start
                                    addLink(LinkAnnotation.Clickable(
                                        tag = "Look up $character",
                                        styles = TextLinkStyles(style = SpanStyle(textDecoration = TextDecoration.Underline)),
                                    ) {
                                        val x = position.linkPositionIn(anchor, offset)
                                        onKanjiClick?.invoke(index, character, x)
                                    }, start, end)
                                }
                                start = end
                            }
                        }
                    }
                    Text(
                        content,
                        Modifier.fillMaxWidth().height(40.dp).alpha(opacity).onGloballyPositioned {
                            position?.coordinates = it
                        },
                        fontSize = size.sp, lineHeight = 40.sp, letterSpacing = 0.sp,
                        textAlign = TextAlign.Center, maxLines = 1,
                        overflow = if (index < currentIndex) TextOverflow.StartEllipsis else TextOverflow.Ellipsis,
                        color = if (active) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                        onTextLayout = { position?.layout = it },
                    )
                }
            }
            // Hints are independent of the three written-word slots. Only truncate
            // when a hint exceeds the full available width inside the card padding.
            val current = story.phrases[currentIndex]
            TimedHint(current.meaning, translationVisible, false,
                Modifier.align(Alignment.TopCenter).offset(y = 8.dp))
            TimedHint(current.reading, readingVisible, true,
                Modifier.align(Alignment.BottomCenter).offset(y = (-8).dp))
        }
    }
}

private class WordPosition {
    var coordinates: LayoutCoordinates? = null
    var layout: TextLayoutResult? = null

    fun linkPositionIn(anchor: WordPosition, start: Int): Float {
        val source = coordinates ?: return 0.5f
        val target = anchor.coordinates ?: return 0.5f
        if (!source.isAttached || !target.isAttached || target.size.width == 0) return 0.5f
        val bounds = layout?.getBoundingBox(start) ?: return 0.5f
        val x = target.localPositionOf(source, Offset(bounds.center.x, 0f)).x
        return (x / target.size.width).coerceIn(0f, 1f)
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
