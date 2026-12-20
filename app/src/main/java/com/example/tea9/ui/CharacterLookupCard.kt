package com.example.tea9.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import com.example.tea9.practice.CharacterLookup
import com.example.tea9.practice.KanjiEntry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.abs

/** Dismisses an outside tap before the target handles its release, while allowing swipe navigation. */
internal class LookupHitArea {
    private var screen: LayoutCoordinates? = null
    private var bounds: Rect? = null

    fun dismissOnOutsideGesture(onDismiss: () -> Unit): Modifier = Modifier
        .onGloballyPositioned { screen = it }
        .pointerInput(onDismiss) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                val start = screen?.takeIf { it.isAttached }?.localToRoot(down.position)
                val startedInside = start?.let { bounds?.contains(it) } == true
                do {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    val change = event.changes.firstOrNull { it.id == down.id } ?: break
                    if (!change.pressed) {
                        val distance = change.position - down.position
                        val slop = viewConfiguration.touchSlop
                        val tappedOutside = !startedInside && distance.getDistance() <= slop
                        val swiped = abs(distance.x) > slop && abs(distance.x) > abs(distance.y)
                        if (tappedOutside) change.consume()
                        if (tappedOutside || swiped) onDismiss()
                        break
                    }
                } while (true)
            }
        }

    fun trackBounds(): Modifier = Modifier.onGloballyPositioned { bounds = it.boundsInRoot() }
}

@Composable
internal fun CharacterLookupCard(character: String, anchor: Float, modifier: Modifier = Modifier) {
    val assets = LocalContext.current.assets
    val uriHandler = LocalUriHandler.current
    val entry by produceState<KanjiEntry?>(null, assets, character) {
        value = withContext(Dispatchers.IO) { CharacterLookup.load(assets).find(character) }
    }
    val current = entry?.takeIf { it.character == character }
    val bringIntoView = remember { BringIntoViewRequester() }
    LaunchedEffect(character, current) {
        withFrameNanos { }
        bringIntoView.bringIntoView()
    }
    val container = MaterialTheme.colorScheme.secondaryContainer
    Column(modifier.fillMaxWidth().bringIntoViewRequester(bringIntoView).testTag("characterLookup")) {
        Canvas(Modifier.fillMaxWidth().height(9.dp)) {
            val halfWidth = 9.dp.toPx()
            val x = (size.width * anchor).coerceIn(halfWidth, (size.width - halfWidth).coerceAtLeast(halfWidth))
            drawPath(Path().apply {
                moveTo(x, 0f)
                lineTo(x + halfWidth, size.height)
                lineTo(x - halfWidth, size.height)
                close()
            }, color = container)
        }
        Card(colors = CardDefaults.cardColors(containerColor = container)) {
            Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(character, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.testTag("lookupCharacter"))
                    if (current != null) {
                        Text("Radical ${current.radical} · ${current.strokeCount} strokes", style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (current != null) {
                    Text(current.meanings.joinToString(", ").ifEmpty { "—" }, style = MaterialTheme.typography.bodyMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LookupReadings("On", current.onReadings, Modifier.weight(1f))
                        LookupReadings("Kun", current.kunReadings, Modifier.weight(1f))
                    }
                }
                Text(
                    buildAnnotatedString {
                        withLink(LinkAnnotation.Clickable(
                            tag = "KANJIDIC2 attribution and license",
                            styles = TextLinkStyles(style = SpanStyle(textDecoration = TextDecoration.Underline)),
                        ) {
                            uriHandler.openUri("https://www.edrdg.org/edrdg/licence.html")
                        }) { append("KANJIDIC2 · EDRDG · CC BY-SA 4.0") }
                    },
                    style = MaterialTheme.typography.labelSmall,
                )
            }
        }
    }
}

@Composable
private fun LookupReadings(label: String, readings: List<String>, modifier: Modifier) {
    Column(modifier) {
        Text(label, style = MaterialTheme.typography.labelSmall)
        Text(readings.joinToString("、").ifEmpty { "—" }, style = MaterialTheme.typography.bodyMedium)
    }
}
