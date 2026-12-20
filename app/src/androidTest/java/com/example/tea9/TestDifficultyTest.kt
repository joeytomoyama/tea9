package com.example.tea9

import android.app.Application
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.test.platform.app.InstrumentationRegistry
import com.example.tea9.data.Tea9Database
import com.example.tea9.practice.*
import com.example.tea9.ui.theme.Tea9Theme
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.*

class TestDifficultyTest {
    @get:Rule val compose = createComposeRule()
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Before fun reset() {
        context.deleteDatabase("tea9.db")
        context.getSharedPreferences("tea9_settings", 0).edit().clear().commit()
    }

    @Test fun resultAndProfileCompareOnlyTheSavedLanguageAndDifficulty() {
        groupedResults(Difficulty.N5, Difficulty.N4)
    }

    @Test fun mandarinResultsAndProfileKeepHskHistoriesSeparate() {
        groupedResults(Difficulty.HSK1, Difficulty.HSK2)
    }

    private fun groupedResults(difficulty: Difficulty, otherDifficulty: Difficulty) {
        val stories = StoryLibrary.forLanguage(difficulty.language)
        val n5 = stories.first { it.difficulty == difficulty }
        val n4 = stories.first { it.difficulty == otherDifficulty }
        val result = TestResult("n5-latest", n5.id, 3, 50, 0)
        val history = listOf(TestResult("n5-first", n5.id, 1, 40, 0),
            TestResult("n4", n4.id, 2, 500, 0))
        Tea9Database(context).use { db -> (history + result).forEach(db::saveResult) }
        val model = Tea9ViewModel(context.applicationContext as Application) { 1_000L }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle { model.openStory(n5); model.showResult(result) }
        compose.onNodeWithText("${difficulty.language.label} · ${difficulty.label}").assertExists()
        compose.onAllNodesWithText("50").assertCountEquals(2) // CPM and this group's personal best.
        compose.onNodeWithText("2").assertExists() // This group's completed tests.
        assertTrue(TestCompletion.from(result, history).isPersonalBest)
        compose.onNodeWithText("View progress").performScrollTo().performClick()
        compose.onNodeWithContentDescription("Typing speed history: 40 CPM, 50 CPM").performScrollTo().assertExists()
        compose.onNodeWithTag("profile").performScrollToNode(hasContentDescription("Typing speed history: 500 CPM"))
        compose.onNodeWithContentDescription("Typing speed history: 500 CPM").assertExists()
    }

    @Test fun timedContinuationSavesPassesAndWrapsWithinItsDifficulty() {
        val a = Story("n5-a", "A", "", listOf(StoryPhrase("あ", "あ", "a")), Difficulty.N5)
        val harder = Story("n4", "Harder", "", listOf(StoryPhrase("え", "え", "e")), Difficulty.N4)
        val b = Story("n5-b", "B", "", listOf(StoryPhrase("い", "い", "i")), Difficulty.N5)
        var clock = 1_000L
        val model = Tea9ViewModel(context.applicationContext as Application, catalogue = listOf(a, harder, b)) { clock }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle {
            model.openStory(a); model.toggleTimer(); model.edit(TextFieldValue("あ"))
        }
        compose.onNodeWithTag("currentWord").assertTextContains("い")
        compose.runOnIdle { clock = 31_000; model.edit(TextFieldValue("い")) }
        compose.onNodeWithTag("countdown").assertTextEquals("00:30")
        compose.onNodeWithTag("currentWord").assertTextContains("あ")
        compose.onNodeWithTag("storyPercentage").assertTextEquals("100%")
        compose.runOnIdle { model.edit(TextFieldValue("あ")); clock = 61_000; model.tick() }
        assertEquals(3, model.history.single().cpm)
        assertEquals(Difficulty.N5, model.history.single().difficulty)
        assertEquals(StudyLanguage.JAPANESE, model.history.single().language)
        assertEquals(a.id, model.history.single().storyId)
        assertEquals("practice", model.route)
        compose.onNodeWithTag("storyPassResult").assertDoesNotExist()
        runBlocking { model.awaitSaved() }
        Tea9Database(context).use { database ->
            val passes = database.passResults()
            assertEquals(listOf(a.id, b.id, a.id), passes.map { it.storyId })
            assertEquals(listOf(2, 0, 2), passes.map { it.score })
            assertEquals(12, passes[1].cpm)
            assertEquals(4L, database.points())
        }
    }

    @Test fun aSingleVeryBasicStoryCanRepeatUntilTheMinuteEnds() {
        singleStoryMinute(Difficulty.N6, "あ", "い")
    }

    @Test fun aSingleMandarinStoryKeepsItsHskGroupAndDraftAtTheDeadline() {
        singleStoryMinute(Difficulty.HSK3, "你", "好")
    }

    private fun singleStoryMinute(difficulty: Difficulty, first: String, second: String) {
        val story = Story("single-${difficulty.name}", "Single story", "", listOf(
            StoryPhrase(first, first, "first"), StoryPhrase(second, second, "second")), difficulty)
        var clock = 1_000L
        val model = Tea9ViewModel(context.applicationContext as Application, catalogue = listOf(story)) { clock }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle {
            model.openStory(story); model.toggleTimer()
            repeat(3) { model.edit(TextFieldValue(first)); model.edit(TextFieldValue(second)) }
            clock = 31_000; model.tick()
        }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("300%")
        compose.onNodeWithTag("countdown").assertTextEquals("00:30")
        compose.runOnIdle {
            model.edit(TextFieldValue("draft", TextRange(5), TextRange(0, 5)))
            clock = 61_000; model.tick(); model.tick()
        }
        compose.onNodeWithTag("countdown").assertDoesNotExist()
        compose.onNodeWithTag("typingInput").assertTextContains("draft")
        assertEquals(TextRange(0, 5), model.input.composition)
        assertEquals("practice", model.route)
        val result = model.history.single()
        assertEquals(6, result.cpm)
        assertEquals(difficulty, result.difficulty)
        assertEquals(difficulty.language, result.language)
    }
}
