package com.example.tea9

import android.app.Application
import android.accessibilityservice.AccessibilityServiceInfo
import android.graphics.Rect
import android.os.SystemClock
import android.view.MotionEvent
import android.view.InputDevice
import android.view.accessibility.AccessibilityNodeInfo
import android.view.accessibility.AccessibilityWindowInfo
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.TextRange
import androidx.test.platform.app.InstrumentationRegistry
import com.example.tea9.data.Tea9Database
import com.example.tea9.practice.StoryLibrary
import com.example.tea9.ui.theme.Tea9Theme
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class SeamlessTestModeTest {
    @get:Rule val compose = createComposeRule()
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext
    private var clock = 1_000L
    private lateinit var model: Tea9ViewModel

    @Before fun reset() { context.deleteDatabase("tea9.db") }
    private fun open(nearEnd: Boolean = false) {
        val story = StoryLibrary.stories.first()
        if (nearEnd) Tea9Database(context).use { it.saveBookmark(story.id, story.phrases.lastIndex) }
        model = Tea9ViewModel(context.applicationContext as Application) { clock }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle { model.openStory(story) }
    }

    @Test fun minuteSpansStoriesThenTypingContinuesAndToastOpensTheRightResult() {
        open(nearEnd = true)
        val first = StoryLibrary.stories.first()
        val last = first.phrases.last()
        compose.onNodeWithTag("typingInput").performClick()
        compose.runOnIdle {
            model.toggleTimer()
            model.edit(TextFieldValue(last.reading))
        }
        assertEquals(StoryLibrary.stories[1].id, model.session!!.story.id)
        compose.onNodeWithTag("typingInput").assertIsFocused()
        compose.onNodeWithTag("countdown").assertTextEquals("01:00")
        val next = StoryLibrary.stories[1].phrases.first()
        compose.runOnIdle { clock += 1_000; model.edit(TextFieldValue(next.reading)) }
        val cpm = last.reading.count { it.isLetter() } + next.reading.count { it.isLetter() }
        compose.runOnIdle {
            model.edit(TextFieldValue("し", TextRange(1), TextRange(0, 1))) // Active IME composition survives expiry.
            clock = 61_000
            model.tick()
        }
        compose.waitUntil(5_000) { compose.onAllNodesWithTag("testCompletionToast").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithText("$cpm CPM · New personal best").assertExists()
        compose.onNodeWithTag("typingInput").assertIsFocused()
        compose.onNodeWithTag("countdown").assertDoesNotExist()
        assertEquals("practice", model.route)
        assertEquals("し", model.input.text)
        assertEquals(TextRange(0, 1), model.input.composition)
        assertEquals(1, model.history.size)
        assertEquals(cpm, model.history.single().cpm)
        assertEquals(first.id, model.history.single().storyId)
        val current = model.session!!.story.phrases[model.session!!.index]
        compose.runOnIdle {
            model.edit(TextFieldValue(current.reading)) // Correct free typing after expiry.
            model.edit(TextFieldValue("続き"))
            repeat(10) { model.tick() }
        }
        assertEquals(1, model.history.size)
        val index = model.session!!.index
        compose.mainClock.advanceTimeBy(500) // Tap only after the library's entrance animation settles.
        compose.onNodeWithTag("testCompletionToast").assertIsDisplayed()
        compose.onNodeWithTag("testCompletionToast").performClick()
        compose.waitUntil(5_000) { model.route == "result" }
        compose.onNodeWithTag("testResultCpm").assertTextEquals("$cpm")
        compose.onNodeWithText("Continue typing").performScrollTo().performClick()
        compose.onNodeWithTag("typingInput").assertTextContains("続き")
        assertEquals(index, model.session!!.index)
    }

    @Test fun toastDoesNotBlockRealKeyboardTouches() {
        open()
        compose.onNodeWithTag("typingInput").performClick()
        val automation = InstrumentationRegistry.getInstrumentation().uiAutomation
        val info = automation.serviceInfo
        val flags = info.flags
        info.flags = flags or AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS
        automation.serviceInfo = info
        try {
            var key: Rect? = null
            fun findKey(node: AccessibilityNodeInfo?): Rect? {
                node ?: return null
                val label = (node.contentDescription ?: node.text)?.toString()?.trim()
                if (label in setOf("a", "q", "あ", "か", "た", "い")) {
                    val bounds = Rect(); node.getBoundsInScreen(bounds)
                    if (!bounds.isEmpty) return bounds
                }
                for (i in 0 until node.childCount) findKey(node.getChild(i))?.let { return it }
                return null
            }
            compose.waitUntil(10_000) {
                key = automation.windows.filter { it.type == AccessibilityWindowInfo.TYPE_INPUT_METHOD }
                    .firstNotNullOfOrNull { findKey(it.root) }
                key != null
            }
            compose.runOnIdle {
                model.toggleTimer()
                model.edit(TextFieldValue("し"))
                clock += 60_000
                model.tick()
            }
            compose.onNodeWithTag("testCompletionToast").assertExists()
            compose.onNodeWithTag("typingInput").assertIsFocused()
            automation.takeScreenshot()?.let { bitmap ->
                java.io.File(context.cacheDir, "seamless-toast.png").outputStream().use {
                    bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, it)
                }
            }
            val bounds = automation.windows.filter { it.type == AccessibilityWindowInfo.TYPE_INPUT_METHOD }
                .firstNotNullOfOrNull { findKey(it.root) } ?: key!!
            println("IME key bounds: $bounds")
            val down = SystemClock.uptimeMillis()
            for (action in listOf(MotionEvent.ACTION_DOWN, MotionEvent.ACTION_UP)) {
                val event = MotionEvent.obtain(down, SystemClock.uptimeMillis(), action,
                    bounds.exactCenterX(), bounds.exactCenterY(), 0)
                event.source = InputDevice.SOURCE_TOUCHSCREEN
                assertTrue(automation.injectInputEvent(event, true)); event.recycle()
                if (action == MotionEvent.ACTION_DOWN) SystemClock.sleep(80)
            }
            compose.waitUntil(5_000) { model.input.text != "し" }
            compose.onNodeWithTag("testCompletionToast").assertExists()
            assertEquals("practice", model.route)
            compose.waitUntil(10_000) { compose.onAllNodesWithTag("testCompletionToast").fetchSemanticsNodes().isEmpty() }
            compose.onNodeWithTag("typingInput").assertIsFocused()
            assertEquals("practice", model.route)
            assertEquals(1, model.history.size)
        } finally {
            info.flags = flags; automation.serviceInfo = info
        }
    }
}
