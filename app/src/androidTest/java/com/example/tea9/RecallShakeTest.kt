package com.example.tea9

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.captureToImage
import androidx.test.platform.app.InstrumentationRegistry
import java.io.File
import androidx.compose.runtime.mutableStateOf
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import com.example.tea9.ui.theme.Tea9Theme
import com.example.tea9.ui.RecallPoints
import com.example.tea9.practice.WordCarousel
import com.example.tea9.practice.StoryLibrary
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import com.example.tea9.practice.RecallTier
import com.example.tea9.ui.RecallMotion
import com.example.tea9.ui.recallResponse
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import kotlin.math.abs

class RecallShakeTest {
    @get:Rule val compose = createComposeRule()
    private val motion = RecallMotion()
    private lateinit var scope: CoroutineScope
    private var job: Job? = null
    private val previewIndex = mutableIntStateOf(1)
    private val previewPoints = mutableLongStateOf(10)
    private val previewTier = mutableStateOf(RecallTier.BEFORE_READING)

    private fun content() {
        compose.mainClock.autoAdvance = false
        compose.setContent {
            val currentScope = rememberCoroutineScope()
            SideEffect { scope = currentScope }
            Tea9Theme {
                Column(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).testTag("preview").padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    Text(if (previewTier.value == RecallTier.BEFORE_TRANSLATION) "Before translation" else "Before hiragana",
                        style = MaterialTheme.typography.titleMedium)
                    RecallPoints(previewPoints.longValue, motion)
                    WordCarousel(StoryLibrary.firstStory, previewIndex.intValue, false, false,
                        Modifier.recallResponse(motion).testTag("shake"))
                }
            }
        }
    }
    private fun trigger(tier: RecallTier) = compose.runOnUiThread {
        job?.cancel()
        previewIndex.intValue++
        previewPoints.longValue++
        job = scope.launch { motion.play(tier) }
    }
    private fun center() = compose.onNodeWithTag("shake").fetchSemanticsNode().boundsInRoot.center.y

    @Test fun fastRewardHasLargerImpulseAndBothSettlePromptly() {
        content()
        val origin = center()
        fun peak(): Float {
            var result = 0f
            repeat(8) { compose.mainClock.advanceTimeBy(16); result = maxOf(result, abs(center() - origin)) }
            return result
        }
        compose.mainClock.advanceTimeBy(350)
        assertEquals(origin, center(), .1f) // Entering with saved points cannot replay a reward.
        trigger(RecallTier.BEFORE_READING)
        val regular = peak()
        assertTrue(regular > .1f)
        compose.mainClock.advanceTimeBy(220)
        assertEquals(origin, center(), .1f)
        trigger(RecallTier.BEFORE_TRANSLATION)
        assertTrue(peak() > regular)
        compose.mainClock.advanceTimeBy(220)
        assertEquals(origin, center(), .1f)
        assertEquals(0f, motion.label.value, .001f)
        if (InstrumentationRegistry.getArguments().getString("tea9.preview") == "true") exportPreview()
    }

    private fun exportPreview() {
        val folder = File(InstrumentationRegistry.getInstrumentation().targetContext.cacheDir, "bounce-preview")
        folder.mkdirs()
        var frame = 0
        fun capture() {
            val bitmap = compose.onNodeWithTag("preview").captureToImage().asAndroidBitmap()
            File(folder, "%03d.png".format(frame++)).outputStream().use {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
            }
        }
        for (tier in listOf(RecallTier.BEFORE_READING, RecallTier.BEFORE_TRANSLATION)) {
            compose.runOnUiThread { previewTier.value = tier }
            compose.mainClock.advanceTimeBy(16)
            repeat(12) { capture() }
            trigger(tier)
            repeat(38) { compose.mainClock.advanceTimeBy(16); capture() }
        }
    }

    @Test fun rapidRewardKeepsCurrentTransformRatherThanSnappingBack() {
        content()
        val origin = center()
        trigger(RecallTier.BEFORE_READING)
        compose.mainClock.advanceTimeBy(48)
        val before = motion.impulse.value
        assertTrue(before > 0f)
        trigger(RecallTier.BEFORE_TRANSLATION)
        assertEquals(before, motion.impulse.value, .001f)
        compose.mainClock.advanceTimeBy(350)
        assertEquals(origin, center(), .1f) // Visually settled, even if the spring has a subpixel tail.
        compose.mainClock.advanceTimeBy(100)
        assertEquals(0f, motion.impulse.value, .001f)
    }

    @Test fun disabledSystemAnimationsLeaveNoTransformOrFloatingLabel() {
        content()
        compose.runOnUiThread {
            scope.launch(object : MotionDurationScale { override val scaleFactor = 0f }) {
                motion.play(RecallTier.BEFORE_TRANSLATION)
            }
        }
        compose.mainClock.advanceTimeBy(64)
        assertEquals(0f, motion.impulse.value, .001f)
        assertEquals(0f, motion.label.value, .001f)
    }
}
