package com.example.tea9

import android.app.Application
import android.database.sqlite.SQLiteDatabase
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.text.input.TextFieldValue
import androidx.test.platform.app.InstrumentationRegistry
import com.example.tea9.practice.*
import com.example.tea9.data.Tea9Database
import com.example.tea9.ui.theme.Tea9Theme
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals

class StoryReplayTest {
    @get:Rule val compose = createComposeRule()
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Before fun reset() { context.deleteDatabase("tea9.db") }

    @Test fun inlineResultShowsPassMetricsAndReplayRetainsTheStoryBest() {
        val story = Story("pass-result-fixture", "Pass metrics", "", listOf(
            StoryPhrase("あ", "あ", "a"), StoryPhrase("い", "い", "i")))
        var clock = 1_000L
        val model = Tea9ViewModel(context.applicationContext as Application, catalogue = listOf(story)) { clock }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle { model.openStory(story) }
        val input = compose.onNodeWithTag("typingInput")
        compose.runOnIdle { clock += 500 }
        input.performTextInput("あ")
        compose.onNodeWithContentDescription("Recall points: 0").assertExists()
        compose.runOnIdle { clock += 1_000 }
        input.performTextInput("い")
        compose.onNodeWithTag("passScore").assertTextContains("3")
        compose.onNodeWithTag("passBest").assertTextContains("3")
        compose.onNodeWithTag("passCpm").assertTextContains("80")
        compose.onNodeWithContentDescription("Recall points: 3").assertExists()
        compose.onNodeWithText("Next story").assertDoesNotExist()
        compose.onNodeWithText("Replay").performClick()
        compose.onNodeWithTag("currentWord").assertTextContains("あ")
        compose.onNodeWithTag("storyPercentage").assertTextEquals("100%")
        compose.runOnIdle { clock += 3_000 }
        input.performTextInput("あ")
        compose.runOnIdle { clock += 3_000 }
        input.performTextInput("い")
        compose.onNodeWithTag("passScore").assertTextContains("0")
        compose.onNodeWithTag("passBest").assertTextContains("3")
        compose.onNodeWithContentDescription("Recall points: 3").assertExists()
        compose.onNodeWithTag("storyPercentage").assertTextEquals("200%")
    }

    @Test fun replayRetriesAFailedCompletionBeforeSavingTheNewPass() {
        val story = Story("retry-pass-fixture", "Pass retry", "", listOf(StoryPhrase("あ", "あ", "a")))
        val application = context.applicationContext as Application
        val model = Tea9ViewModel(application, catalogue = listOf(story)) { 1_000L }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle { model.openStory(story) }
        runBlocking { model.awaitSaved() }

        val path = context.getDatabasePath("tea9.db").path
        SQLiteDatabase.openDatabase(path, null, SQLiteDatabase.OPEN_READWRITE).use { sql ->
            // Fail the progress write after the pass result insert has already run.
            sql.execSQL("""CREATE TRIGGER reject_terminal_bookmark BEFORE INSERT ON bookmarks
                WHEN NEW.story_id = 'retry-pass-fixture' AND NEW.phrase_index = 1
                BEGIN SELECT RAISE(ABORT, 'storage unavailable'); END""")
            compose.onNodeWithTag("typingInput").performTextInput("あ")
            compose.onNodeWithTag("passScore").assertTextContains("2")
            compose.waitUntil(10_000) { model.storageError != null }
            Tea9Database(context).use { saved ->
                assertEquals(0, saved.progress().getValue(story.id).completedPasses)
                assertEquals(0L, saved.points())
            }
            sql.execSQL("DROP TRIGGER reject_terminal_bookmark")
        }

        compose.onNodeWithText("Replay").performClick()
        runBlocking { model.awaitSaved() }
        Tea9Database(context).use { saved ->
            val replay = saved.progress().getValue(story.id)
            assertEquals(0, replay.index)
            assertEquals(1, replay.completedPasses)
            assertEquals(listOf(2), saved.passResults().map { it.score })
            assertEquals(2L, saved.points())
        }
    }

    @Test fun completedStoryReplaysAndKeepsCumulativeProgressOnReopening() {
        val story = StoryLibrary.stories.last()
        val model = Tea9ViewModel(context.applicationContext as Application) { 1_000L }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle { model.openStory(story) }
        compose.runOnIdle { story.phrases.forEach { model.edit(TextFieldValue(it.reading)) } }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("100%")
        compose.runOnIdle { model.back(); model.openStory(story) }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("100%")
        compose.onNodeWithTag("currentWord").assertTextContains(story.phrases.first().text)
        compose.runOnIdle { model.edit(TextFieldValue(story.phrases.first().reading)) }
        val savedIndex = model.session!!.index
        compose.runOnIdle { model.back(); model.openStory(story) }
        assertEquals(savedIndex, model.session!!.index)
        compose.runOnIdle { story.phrases.drop(1).forEach { model.edit(TextFieldValue(it.reading)) } }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("200%")
        compose.runOnIdle { model.tick(); model.tick() }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("200%")
    }

    @Test fun replayShows150PercentAndEachCompletedPassCountsOnce() {
        val story = Story("replay-fixture", "Replay", "Two equal chunks", listOf(
            StoryPhrase("あ", "あ", "a"), StoryPhrase("い", "い", "i")))
        val model = Tea9ViewModel(context.applicationContext as Application, catalogue = listOf(story)) { 1_000L }
        compose.setContent { Tea9Theme { PracticeScreen(model) } }
        compose.waitUntil(10_000) { model.ready }
        compose.runOnIdle {
            model.openStory(story)
            model.edit(TextFieldValue("あ")); model.edit(TextFieldValue("い"))
        }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("100%")
        compose.runOnIdle { model.back(); model.openStory(story); model.edit(TextFieldValue("あ")) }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("150%")
        compose.runOnIdle { model.back(); model.openStory(story) }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("150%")
        compose.onNodeWithTag("currentWord").assertTextContains("い")
        compose.runOnIdle { model.edit(TextFieldValue("い")); model.submit(); model.tick() }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("200%")
        compose.runOnIdle {
            model.back(); model.openStory(story)
            model.edit(TextFieldValue("あ")); model.edit(TextFieldValue("い"))
        }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("300%")
        compose.runOnIdle { model.restart() }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("0%")
    }

    @Test fun cumulativeProgressAndPartialReplaySurviveANewAppModel() {
        val story = StoryLibrary.stories.last()
        val application = context.applicationContext as Application
        val first = Tea9ViewModel(application) { 1_000L }
        val displayed = mutableStateOf(first)
        compose.setContent { Tea9Theme { PracticeScreen(displayed.value) } }
        compose.waitUntil(10_000) { first.ready }
        compose.runOnIdle {
            first.openStory(story)
            story.phrases.forEach { first.edit(TextFieldValue(it.reading)) }
            first.back(); first.openStory(story)
            first.edit(TextFieldValue(story.phrases.first().reading))
            first.back()
        }
        // Reopen through the app’s public loading interface after its queued writes finish.
        compose.onNodeWithTag("stories").assertExists()
        runBlocking { first.awaitSaved() }
        val reopened = Tea9ViewModel(application) { 2_000L }
        compose.waitUntil(10_000) { reopened.ready }
        compose.runOnIdle { displayed.value = reopened; reopened.openStory(story) }
        compose.onNodeWithTag("currentWord").assertTextContains(story.phrases[1].text)
        assertEquals(1, reopened.session!!.index)
        assertEquals(1, reopened.progressFor(story).completedPasses)
        compose.runOnIdle { story.phrases.drop(1).forEach { reopened.edit(TextFieldValue(it.reading)) } }
        compose.onNodeWithTag("storyPercentage").assertTextEquals("200%")
    }
}
