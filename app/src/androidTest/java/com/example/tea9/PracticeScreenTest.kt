package com.example.tea9

import android.app.Application
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputConnection
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.platform.InterceptPlatformTextInput
import androidx.compose.ui.platform.PlatformTextInputInterceptor
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.test.*
import kotlinx.coroutines.awaitCancellation
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.tea9.practice.StoryLibrary
import com.example.tea9.ui.theme.Tea9Theme
import org.junit.Rule
import org.junit.Test
import org.junit.Before
import org.junit.Assert.assertEquals
import com.example.tea9.practice.RecallTier
import androidx.test.platform.app.InstrumentationRegistry

@OptIn(ExperimentalTestApi::class)
class PracticeScreenTest {
    @get:Rule val compose = createComposeRule()

    @Before fun clearProgress() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        context.deleteDatabase("tea9.db")
        context.getSharedPreferences("tea9_settings", android.content.Context.MODE_PRIVATE)
            .edit().clear().commit()
    }

    private fun openFirstStory() {
        compose.waitUntil(10_000) { compose.onAllNodesWithTag("jump-N2").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithTag("stories").performScrollToKey("a-small-step")
        compose.onNodeWithTag("story-a-small-step").performClick()
    }

    @Test fun difficultyLinksJumpThroughGroupsAndKeepHeaderAvailable() {
        compose.setContent { Tea9Theme { PracticeScreen() } }
        compose.waitUntil(10_000) { compose.onAllNodesWithTag("heading-N6").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithTag("heading-N6").assertTextEquals("Very basic").assertIsDisplayed()
        compose.onNodeWithTag("jump-N6").assertTextEquals("Very basic").assertIsDisplayed()
        compose.onNodeWithText("はじめまして").assertIsDisplayed()
        compose.onNodeWithTag("jump-N1").performClick()
        compose.onNodeWithTag("heading-N1").assertIsDisplayed()
        compose.onNodeWithText("余白の記録").assertIsDisplayed()
        compose.onNodeWithContentDescription("Profile").assertIsDisplayed()
        compose.onNodeWithTag("stopwatch").assertIsDisplayed()
        compose.onNodeWithTag("jump-N4").performClick()
        compose.onNodeWithTag("heading-N4").assertIsDisplayed()
        compose.onNodeWithText("となりの庭").assertIsDisplayed()
        compose.onNodeWithTag("jump-N6").performClick()
        compose.onNodeWithTag("story-first-greetings").performClick()
        compose.onNodeWithTag("currentWord").assertTextContains("はじめまして。")
        compose.onNodeWithTag("typingInput").performTextInput("はじめまして")
        compose.onNodeWithTag("currentWord").assertTextContains("わたしは")
    }

    @Test fun starterStoryAcceptsReadingAndResumesItsSavedWord() {
        compose.setContent { Tea9Theme { PracticeScreen() } }
        compose.waitUntil(10_000) { compose.onAllNodesWithTag("stories").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithTag("stories").performScrollToKey("morning-water")
        compose.onNodeWithTag("story-morning-water").performClick()
        compose.onNodeWithTag("currentWord").assertTextContains("あさです。")
        compose.onNodeWithTag("typingInput").performTextInput("あさです")
        compose.onNodeWithTag("currentWord").assertTextContains("わたしは")
        compose.onNodeWithText("Back").performScrollTo().performClick()
        compose.onNodeWithTag("stories").performScrollToKey("morning-water")
        compose.onNodeWithTag("story-morning-water").performClick()
        compose.onNodeWithTag("currentWord").assertTextContains("わたしは")
    }

    @Test fun browsingKeepsTheDraftAndRequiredChunkUntilTheCommitRecenters() {
        compose.setContent { Tea9Theme { PracticeScreen() } }
        openFirstStory()
        val input = compose.onNodeWithTag("typingInput")
        val carousel = compose.onNodeWithTag("wordCarousel")
        val centeredChunk = compose.onNodeWithTag("currentWord")
        input.performTextInput("しょう")
        carousel.performTouchInput { swipeRight() }
        centeredChunk.assertTextContains("将来の")
        repeat(2) { carousel.performTouchInput { swipeLeft() } }
        centeredChunk.assertTextContains("見失った")
        input.assertTextContains("しょう").assertIsFocused()
        compose.onNodeWithTag("storyPercentage").assertTextEquals("0%")
        input.performTextInput("らいの")
        centeredChunk.assertTextContains("目標を")
        input.assertTextContains("")
    }

    @OptIn(ExperimentalComposeUiApi::class)
    @Test fun lookupTargetsOneKanjiAndDismissesWithoutInterruptingComposition() {
        var connection: InputConnection? = null
        val keyboard = PlatformTextInputInterceptor { request, _ ->
            connection = request.createInputConnection(EditorInfo())
            awaitCancellation()
        }
        compose.setContent { InterceptPlatformTextInput(keyboard) { Tea9Theme { PracticeScreen() } } }
        openFirstStory()
        val input = compose.onNodeWithTag("typingInput")
        val carousel = compose.onNodeWithTag("wordCarousel")
        input.performScrollTo().performClick()
        compose.waitUntil { connection != null }
        val composition = connection!!
        compose.runOnIdle { composition.setComposingText("しょう", 1) }
        carousel.performTouchInput { swipeLeft() }
        tapCenteredCharacter(2) // を
        compose.onNodeWithTag("characterLookup").assertDoesNotExist()
        tapCenteredCharacter(1) // 標
        compose.onNodeWithTag("lookupCharacter").assertTextEquals("標")
        compose.waitUntil(5_000) {
            compose.onAllNodesWithText("Radical 木 · 15 strokes").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("signpost", substring = true).assertExists()
        compose.onNodeWithText("ヒョウ").assertExists()
        compose.onNodeWithText("しるべ、しるし").assertExists()
        input.assertTextContains("しょう").assertIsFocused()
        compose.onNodeWithText("tea9").performTouchInput { click() }
        compose.onNodeWithTag("characterLookup").assertDoesNotExist()
        tapCenteredCharacter(0) // 目
        compose.onNodeWithTag("lookupCharacter").assertTextEquals("目")
        carousel.performTouchInput { swipeRight() }
        compose.onNodeWithTag("characterLookup").assertDoesNotExist()
        compose.onNodeWithTag("currentWord").assertTextContains("将来の")
        input.assertTextContains("しょう").assertIsFocused()
        tapCenteredCharacter(0) // 将
        compose.onNodeWithTag("lookupCharacter").assertTextEquals("将")
        compose.runOnIdle { composition.setComposingText("しょうらい", 1) }
        compose.onNodeWithTag("characterLookup").assertDoesNotExist()
        input.assertTextContains("しょうらい").assertIsFocused()
        compose.runOnIdle {
            org.junit.Assert.assertSame(composition, connection)
            composition.commitText("しょうらいの", 1)
        }
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
    }

    private fun tapCenteredCharacter(offset: Int) {
        val word = compose.onNodeWithTag("currentWord")
        val layouts = mutableListOf<TextLayoutResult>()
        word.performSemanticsAction(SemanticsActions.GetTextLayoutResult) { it(layouts) }
        word.performTouchInput {
            val glyph = layouts.single().getBoundingBox(offset)
            click(glyph.center.copy(y = center.y))
        }
    }

    @OptIn(ExperimentalComposeUiApi::class)
    @Test fun tappingBackOutsideLookupDismissesItWithoutLeavingPracticeOrDiscardingComposition() {
        var connection: InputConnection? = null
        val keyboard = PlatformTextInputInterceptor { request, _ ->
            connection = request.createInputConnection(EditorInfo())
            awaitCancellation()
        }
        compose.setContent { InterceptPlatformTextInput(keyboard) { Tea9Theme { PracticeScreen() } } }
        openFirstStory()
        val input = compose.onNodeWithTag("typingInput")
        input.performScrollTo().performClick()
        compose.waitUntil { connection != null }
        val composition = connection!!
        compose.runOnIdle { composition.setComposingText("しょう", 1) }
        tapCenteredCharacter(0)
        compose.onNodeWithTag("characterLookup").assertExists()

        compose.onNodeWithText("Back").performScrollTo().performTouchInput { click() }

        compose.onNodeWithTag("characterLookup").assertDoesNotExist()
        input.assertTextContains("しょう").assertIsFocused()
        compose.runOnIdle {
            org.junit.Assert.assertSame(composition, connection)
            composition.commitText("しょうらいの", 1)
        }
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
    }

    @Test fun earlyCommitsKeepLifetimePointsUnchangedDuringThePass() {
        var clock = 1_000L
        val model = Tea9ViewModel(InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as android.app.Application) { clock }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { compose.onAllNodesWithTag("stories").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithTag("stories").performScrollToKey("morning-water")
        compose.onNodeWithTag("story-morning-water").performClick()
        compose.onNodeWithContentDescription("Recall points: 0").assertExists()
        compose.onNodeWithTag("typingInput").performTextInput("あさです")
        compose.onNodeWithContentDescription("Recall points: 0").assertExists()
        compose.runOnIdle { assertEquals(RecallTier.BEFORE_TRANSLATION, model.lastRewardTier) }
        compose.onNodeWithTag("typingInput").performImeAction() // Empty confirmation cannot award again.
        compose.onNodeWithContentDescription("Recall points: 0").assertExists()
        compose.runOnIdle { clock += 4_000; model.tick() }
        compose.onNodeWithText("I").assertExists()
        compose.onNodeWithTag("typingInput").performTextInput("わたしは")
        compose.onNodeWithContentDescription("Recall points: 0").assertExists()
        compose.runOnIdle { assertEquals(RecallTier.BEFORE_READING, model.lastRewardTier) }
        compose.runOnIdle { clock += 8_000; model.tick() }
        compose.onNodeWithText("みずを").assertExists()
        compose.onNodeWithTag("typingInput").performTextInput("みずを")
        compose.onNodeWithContentDescription("Recall points: 0").assertExists()
    }

    @Test fun revealsMeaningThenHiragana() {
        var clock = 1_000L
        val app = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as Application
        val model = Tea9ViewModel(app) { clock }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        openFirstStory()
        compose.runOnIdle { clock += 5_999; model.tick() }
        compose.onNodeWithText("for the future").assertDoesNotExist()
        compose.onNodeWithText("しょうらいの").assertDoesNotExist()
        compose.runOnIdle { clock++; model.tick() }
        compose.onNodeWithText("for the future").assertExists()
        tapCenteredCharacter(0)
        compose.onNodeWithTag("characterLookup").assertExists()
        compose.runOnIdle { clock += 9_999; model.tick() }
        compose.onNodeWithText("しょうらいの").assertDoesNotExist()
        compose.runOnIdle { clock++; model.tick() }
        compose.onNodeWithText("しょうらいの").assertExists()
        compose.onNodeWithTag("characterLookup").assertExists()
    }

    @Test fun validatesInputLocksCompletedWordsAndRestarts() {
        compose.setContent { Tea9Theme { PracticeScreen() } }
        openFirstStory()
        compose.onNodeWithText("Your Japanese text or hiragana").performTextInput("wrong")
        compose.onNodeWithText("Your Japanese text or hiragana").performImeAction()
        compose.onNodeWithText("That doesn’t match yet. Check the phrase or wait for a hint.").assertExists()
        compose.onNodeWithText("Your Japanese text or hiragana").performTextClearance()
        compose.onNodeWithText("Your Japanese text or hiragana").performTextInput("しょうらいの")
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
        compose.onNodeWithText("Your Japanese text or hiragana").performKeyInput { pressKey(Key.Backspace) }
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
        compose.onNodeWithText("Your Japanese text or hiragana").performTextInput("も")
        compose.onNodeWithText("Your Japanese text or hiragana").performKeyInput { pressKey(Key.Backspace) }
        compose.onNodeWithTag("typingInput").assertTextContains("")
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
        compose.onNodeWithText("Your Japanese text or hiragana").performTextInput("もくひょうを")
        compose.onNodeWithTag("currentWord").assertTextContains("見失った")
        compose.onNodeWithText("Pause").assertDoesNotExist()
        compose.onNodeWithText("Resume").assertDoesNotExist()
        compose.onNodeWithText("Restart").performScrollTo().performClick()
        compose.onNodeWithText("Keep progress").assertExists()
        compose.onAllNodesWithText("Restart").onLast().performClick()
        compose.onNodeWithTag("currentWord").assertTextContains("将来の")
    }

    @OptIn(ExperimentalComposeUiApi::class)
    @Test fun finishesInlineAndWaitsForNextStoryDuringFreePractice() {
        // Drive a real InputConnection without Gboard's asynchronous suggestions
        // racing synthetic text commands during this rapid, whole-story test.
        var connection: InputConnection? = null
        val keyboard = PlatformTextInputInterceptor { request, _ ->
            connection = request.createInputConnection(EditorInfo())
            awaitCancellation()
        }
        compose.setContent { InterceptPlatformTextInput(keyboard) { Tea9Theme { PracticeScreen() } } }
        openFirstStory()
        compose.onNodeWithText(StoryLibrary.firstStory.text).assertDoesNotExist()
        compose.onNodeWithTag("typingInput").performScrollTo().performClick()
        compose.waitUntil { connection != null }
        StoryLibrary.firstStory.phrases.forEach { phrase ->
            compose.onNodeWithTag("currentWord").assertTextContains(phrase.text)
            compose.runOnIdle { connection!!.commitText(phrase.reading, 1) }
        }
        compose.onNodeWithTag("storyPassResult").assertExists()
        compose.onNodeWithTag("storyPercentage").assertTextEquals("100%")
        compose.onNodeWithText("Next story").performClick()
        val next = StoryLibrary.stories[StoryLibrary.stories.indexOf(StoryLibrary.firstStory) + 1]
        compose.waitUntil(3_000) { compose.onAllNodesWithText(next.title).fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithText(next.title).assertExists()
        compose.onNodeWithTag("currentWord").assertTextContains(next.phrases.first().text)
        compose.onNodeWithTag("storyPercentage").assertTextEquals("0%")
    }

    @Test fun stopwatchCanBeSwitchedOnMidWordWithoutReplacingDraft() {
        compose.setContent { Tea9Theme { PracticeScreen() } }
        openFirstStory()
        compose.onNodeWithTag("typingInput").performTextInput("しょ")
        compose.onNodeWithTag("stopwatch").performClick()
        compose.onNodeWithTag("countdown").assertExists()
        compose.onNodeWithTag("typingInput").assertTextContains("しょ")
        compose.onNodeWithTag("stopwatch").performClick()
        compose.onNodeWithTag("countdown").assertDoesNotExist()
        compose.onNodeWithTag("typingInput").assertTextContains("しょ")
    }

    @Test fun timerWaitsForNewTypingAndKeepsRunningAfterDraftIsCleared() {
        compose.setContent { Tea9Theme { PracticeScreen() } }
        openFirstStory()
        compose.onNodeWithTag("typingInput").performTextInput("しょ")
        compose.onNodeWithTag("stopwatch").performClick()
        compose.onNodeWithTag("countdown").assertTextEquals("01:00")
        fun waitPastOneSecond() {
            val start = android.os.SystemClock.elapsedRealtime()
            compose.waitUntil(3_000) { android.os.SystemClock.elapsedRealtime() - start >= 1_200 }
        }
        waitPastOneSecond()
        compose.onNodeWithTag("countdown").assertTextEquals("01:00")
        compose.onNodeWithTag("typingInput").performTextClearance()
        waitPastOneSecond()
        compose.onNodeWithTag("countdown").assertTextEquals("01:00")
        compose.onNodeWithTag("typingInput").performTextInput("し")
        compose.waitUntil(3_000) {
            compose.onAllNodesWithText("00:59").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithTag("currentWord").assertTextContains("将来の")
        compose.onNodeWithTag("typingInput").performTextClearance()
        compose.waitUntil(3_000) {
            compose.onAllNodesWithText("00:58").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test fun profileRendersPersistedHistoryAndGraph() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        com.example.tea9.data.Tea9Database(context).use { db ->
            db.saveResult(com.example.tea9.practice.TestResult("chart-check", "a-small-step", 123, 86, 0))
        }
        compose.setContent { Tea9Theme { PracticeScreen() } }
        compose.waitUntil(10_000) { compose.onAllNodesWithContentDescription("Profile").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithContentDescription("Profile").performClick()
        compose.onNodeWithText("Latest CPM").assertExists()
        compose.onNodeWithText("Typing speed").performScrollTo().assertIsDisplayed()
        compose.onNodeWithContentDescription("Typing speed history: 86 CPM").assertExists()
    }

    @OptIn(ExperimentalComposeUiApi::class)
    @Test fun japaneseCompositionAndSoftKeyboardBackspace() {
        var connection: InputConnection? = null
        var keyboardLanguage: String? = null
        val keyboard = PlatformTextInputInterceptor { request, _ ->
            val info = EditorInfo()
            connection = request.createInputConnection(info)
            keyboardLanguage = info.hintLocales?.get(0)?.language
            awaitCancellation()
        }
        compose.setContent {
            InterceptPlatformTextInput(keyboard) { Tea9Theme { PracticeScreen() } }
        }
        openFirstStory()
        compose.onNodeWithText("Your Japanese text or hiragana").performScrollTo().performClick()
        compose.waitUntil { connection != null }
        org.junit.Assert.assertEquals("ja", keyboardLanguage)
        compose.onNodeWithTag("stopwatch").performClick()
        compose.onNodeWithTag("countdown").assertTextEquals("01:00")
        compose.runOnIdle { connection!!.setComposingText("将来の", 1) }
        compose.waitUntil(3_000) {
            compose.onAllNodesWithText("00:59").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithTag("currentWord").assertTextContains("将来の")
        compose.runOnIdle { connection!!.commitText("将来の", 1) }
        compose.onNodeWithContentDescription("Recall points: 0").assertExists()
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
        // Confirming twice must not skip another word.
        compose.runOnIdle { connection!!.finishComposingText() }
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
        // Deleting on an empty draft cannot reopen a completed word.
        compose.runOnIdle { connection!!.deleteSurroundingText(1, 0) }
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
        // Direct committed hiragana is also accepted (no composition span required).
        compose.runOnIdle { connection!!.commitText("もくひょうを", 1) }
        compose.onNodeWithTag("currentWord").assertTextContains("見失った")
        compose.runOnIdle { connection!!.setComposingText("み", 1) }
        compose.runOnIdle { connection!!.deleteSurroundingTextInCodePoints(1, 0) }
        compose.onNodeWithTag("typingInput").assertTextContains("")
        compose.onNodeWithTag("currentWord").assertTextContains("見失った")
        compose.runOnIdle { connection!!.finishComposingText() }
        compose.runOnIdle { connection!!.deleteSurroundingTextInCodePoints(1, 0) }
        compose.onNodeWithTag("currentWord").assertTextContains("見失った")
        compose.runOnIdle { connection!!.deleteSurroundingText(1, 0) }
        compose.onNodeWithTag("currentWord").assertTextContains("見失った")
    }

}
