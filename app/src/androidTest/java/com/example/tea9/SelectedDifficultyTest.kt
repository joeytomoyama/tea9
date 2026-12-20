package com.example.tea9

import android.app.Application
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import com.example.tea9.practice.Difficulty
import com.example.tea9.practice.StoryLibrary
import com.example.tea9.ui.theme.Tea9Theme
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class SelectedDifficultyTest {
    @get:Rule val compose = createComposeRule()
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext
    private fun newModel() = Tea9ViewModel(context.applicationContext as Application)

    @Before fun reset() {
        context.deleteDatabase("tea9.db")
        context.getSharedPreferences("tea9_settings", 0).edit().clear().commit()
    }

    @Test fun selectedDifficultySurvivesBrowsingStoriesAndRelaunch() {
        val model = mutableStateOf(newModel())
        compose.setContent { Tea9Theme { key(model.value) { PracticeScreen(model.value) } } }
        compose.waitUntil(10_000) { model.value.ready }
        compose.onNodeWithTag("jump-N4").performClick().assertIsSelected()
        compose.onNodeWithTag("heading-N4").assertIsDisplayed()

        val differentLevelStory = StoryLibrary.stories.first { it.difficulty == Difficulty.N2 }
        compose.onNodeWithTag("stories").performScrollToKey(differentLevelStory.id)
        compose.onNodeWithTag("jump-N4").assertIsSelected()
        compose.onNodeWithTag("story-${differentLevelStory.id}").performClick()
        compose.onNodeWithText("Back").performScrollTo().performClick()
        compose.onNodeWithTag("heading-N4").assertIsDisplayed()
        compose.onNodeWithTag("jump-N4").assertIsSelected()

        compose.onNodeWithTag("language-MANDARIN").performClick()
        compose.onNodeWithTag("hskLevels").performScrollToKey("HSK9")
        compose.onNodeWithTag("jump-HSK9").performClick().assertIsSelected()
        compose.onNodeWithTag("heading-HSK9").assertIsDisplayed()
        compose.onNodeWithTag("language-JAPANESE").performClick()
        compose.onNodeWithTag("jump-N4").assertIsSelected()
        compose.onNodeWithTag("heading-N4").assertIsDisplayed()

        compose.onNodeWithTag("stories").performScrollToKey(differentLevelStory.id)
        compose.runOnIdle { model.value = newModel() }
        compose.waitUntil(10_000) { model.value.ready }
        compose.onNodeWithTag("jump-N4").assertIsSelected()
        compose.onNodeWithTag("heading-N4").assertIsDisplayed()
        compose.onNodeWithTag("language-MANDARIN").performClick()
        compose.onNodeWithTag("jump-HSK9").assertIsSelected().assertIsDisplayed()
        compose.onNodeWithTag("heading-HSK9").assertIsDisplayed()
    }
}
