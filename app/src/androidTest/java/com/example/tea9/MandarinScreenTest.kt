package com.example.tea9

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputConnection
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.InterceptPlatformTextInput
import androidx.compose.ui.platform.PlatformTextInputInterceptor
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.test.platform.app.InstrumentationRegistry
import com.example.tea9.data.Tea9Database
import com.example.tea9.practice.*
import com.example.tea9.ui.theme.Tea9Theme
import kotlinx.coroutines.awaitCancellation
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.*
import java.io.File

@OptIn(ExperimentalTestApi::class)
class MandarinScreenTest {
    @get:Rule val compose = createComposeRule()
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext
    private var clock = 1_000L
    private fun newModel() = Tea9ViewModel(context.applicationContext as Application) { clock }
    @Before fun reset() {
        context.deleteDatabase("tea9.db")
        context.getSharedPreferences("tea9_settings", Context.MODE_PRIVATE).edit().clear().commit()
    }
    @After fun restoreDefaultLanguage() {
        context.getSharedPreferences("tea9_settings", Context.MODE_PRIVATE).edit().clear().commit()
    }
    private fun screenshot(name: String) {
        InstrumentationRegistry.getInstrumentation().uiAutomation.takeScreenshot()?.let { image ->
            File(context.cacheDir, name).outputStream().use { image.compress(Bitmap.CompressFormat.PNG, 100, it) }
        }
    }

    @Test fun languageSwitchShowsNineHskGroupsAndTimedPinyinHints() {
        val model = newModel()
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.onNodeWithTag("language-MANDARIN").performClick()
        compose.onNodeWithTag("heading-ZH_BASIC").assertTextEquals("Very basic")
        compose.onNodeWithText("你好").assertIsDisplayed()
        compose.onNodeWithTag("hskLevels").performScrollToKey("HSK9")
        compose.onNodeWithTag("jump-HSK9").performClick()
        compose.onNodeWithTag("heading-HSK9").assertIsDisplayed()
        compose.onNodeWithText("记录里的沉默").assertIsDisplayed()
        compose.onNodeWithTag("hskLevels").performScrollToKey("HSK1")
        compose.onNodeWithTag("jump-HSK1").performClick()
        screenshot("mandarin-menu.png")
        compose.onNodeWithTag("story-zh-new-neighbor").performClick()
        compose.onNodeWithText("Your Chinese text").assertExists()
        compose.onNodeWithTag("currentWord").assertTextContains("今天")
        compose.onNodeWithText("today").assertDoesNotExist()
        compose.runOnIdle { clock = 4_000; model.tick() }
        compose.onNodeWithText("today").assertExists()
        compose.onNodeWithText("jīn tiān").assertDoesNotExist()
        compose.runOnIdle { clock = 9_000; model.tick() }
        compose.onNodeWithText("jīn tiān").assertExists()
        compose.mainClock.advanceTimeBy(1_100)
        screenshot("mandarin-hints.png")
    }

    @OptIn(ExperimentalComposeUiApi::class)
    @Test fun chineseKeyboardHintCompositionRewardsAndLockedWords() {
        var connection: InputConnection? = null
        var locale: String? = null
        val keyboard = PlatformTextInputInterceptor { request, _ ->
            val info = EditorInfo()
            connection = request.createInputConnection(info)
            locale = info.hintLocales?.get(0)?.toLanguageTag()
            awaitCancellation()
        }
        val model = newModel()
        compose.setContent { InterceptPlatformTextInput(keyboard) { Tea9Theme { PracticeScreen(model) } } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle { model.openStory(StoryLibrary.find("zh-new-neighbor")) }
        compose.onNodeWithTag("typingInput").performClick()
        compose.waitUntil { connection != null }
        assertEquals("zh-CN", locale)
        compose.onNodeWithTag("stopwatch").performClick()
        compose.onNodeWithTag("countdown").assertTextEquals("01:00")
        compose.runOnIdle { connection!!.setComposingText("jintian", 1) }
        compose.runOnIdle { clock += 1_000; model.tick() }
        compose.onNodeWithTag("countdown").assertTextEquals("00:59")
        compose.onNodeWithTag("currentWord").assertTextContains("今天")
        compose.runOnIdle { connection!!.commitText("今天", 1) }
        compose.onNodeWithTag("currentWord").assertTextContains("是")
        compose.onNodeWithContentDescription("Recall points: 1").assertExists()
        compose.runOnIdle { connection!!.deleteSurroundingText(1, 0) }
        compose.onNodeWithTag("currentWord").assertTextContains("是")
        compose.runOnIdle { model.back(); model.openStory(StoryLibrary.find("zh-new-neighbor")) }
        compose.onNodeWithTag("currentWord").assertTextContains("是")
    }

    @Test fun storedLanguageBookmarksAndGraphStayIndependent() {
        Tea9Database(context).use {
            it.saveBookmark("a-small-step", 2)
            it.saveBookmark("zh-new-neighbor", 3)
            it.saveResult(TestResult("j", "a-small-step", 1, 300, 0))
            it.saveResult(TestResult("c", "zh-new-neighbor", 2, 50, 0))
        }
        val model = newModel()
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.onNodeWithTag("language-MANDARIN").performClick()
        compose.onNodeWithContentDescription("Profile").performClick()
        compose.onNodeWithText("Mandarin · one-minute tests").assertExists()
        compose.onNodeWithContentDescription("Typing speed history: 50 CPM").performScrollTo().assertExists()
        assertEquals(1, model.historyFor().size)
        compose.onNodeWithTag("language-JAPANESE").performScrollTo().performClick()
        compose.onNodeWithContentDescription("Typing speed history: 300 CPM").performScrollTo().assertExists()
        compose.runOnIdle { model.selectLanguage(StudyLanguage.MANDARIN) }
        val reopened = newModel()
        compose.waitUntil(10_000) { reopened.ready }
        assertEquals(StudyLanguage.MANDARIN, reopened.language)
        assertEquals(3, reopened.bookmarks["zh-new-neighbor"])
        assertEquals(2, reopened.bookmarks["a-small-step"])
        assertEquals(50, reopened.historyFor().single().cpm)
        assertEquals(300, reopened.historyFor(StudyLanguage.JAPANESE).single().cpm)
    }

    @Test fun minuteCrossesChineseStoriesAndToastDoesNotInterruptTyping() {
        val first = StoryLibrary.chinese.first()
        val next = StoryLibrary.chinese[1]
        Tea9Database(context).use {
            it.saveBookmark(first.id, first.phrases.lastIndex)
            it.saveResult(TestResult("j-best", "a-small-step", 1, 999, 0))
        }
        val model = newModel()
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle {
            model.openStory(first)
            model.toggleTimer()
            model.edit(TextFieldValue(first.phrases.last().text))
        }
        assertEquals(next.id, model.session!!.story.id)
        compose.runOnIdle {
            clock += 1_000
            model.edit(TextFieldValue(next.phrases.first().text))
            model.edit(TextFieldValue("中", TextRange(1), TextRange(0, 1)))
            clock = 61_000
            model.tick()
        }
        compose.onNodeWithTag("testCompletionToast").assertExists()
        assertEquals("practice", model.route)
        assertEquals("中", model.input.text)
        assertEquals(TextRange(0, 1), model.input.composition)
        val expected = StudyLanguage.MANDARIN.score(first.phrases.last()) + StudyLanguage.MANDARIN.score(next.phrases.first())
        assertEquals(expected, model.historyFor().single().cpm)
        assertTrue(model.completionToast!!.isPersonalBest)
        assertEquals(999, model.historyFor(StudyLanguage.JAPANESE).single().cpm)
        assertEquals(StudyLanguage.MANDARIN, model.session!!.story.language)
        compose.runOnIdle { repeat(5) { model.tick() } }
        assertEquals(1, model.historyFor().size)
    }
}
