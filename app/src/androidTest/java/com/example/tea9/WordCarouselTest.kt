package com.example.tea9

import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.tea9.practice.StoryLibrary
import com.example.tea9.practice.WordCarousel
import com.example.tea9.ui.theme.Tea9Theme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class WordCarouselTest {
    @get:Rule val compose = createComposeRule()

    @Test fun hiraganaIsHiddenUntilEightSeconds() {
        val elapsed = mutableLongStateOf(7_999)
        compose.setContent { Tea9Theme { WordCarousel(StoryLibrary.firstStory, 0, elapsed.longValue) } }
        compose.onNodeWithText("for the future").assertExists()
        compose.onNodeWithText("しょうらいの").assertDoesNotExist()
        compose.runOnIdle { elapsed.longValue = 8_000 }
        compose.onNodeWithText("しょうらいの").assertExists()
    }

    @Test fun firstWordHasEmptyLeftSlotAndStaysCenteredWhenAdvancingAndResetting() {
        val index = mutableIntStateOf(0)
        compose.setContent { Tea9Theme { WordCarousel(StoryLibrary.firstStory, index.intValue, 0) } }
        compose.onNodeWithTag("previousWord").assertDoesNotExist()
        compose.onNodeWithTag("nextWord").assertTextContains("目標を")
        assertCurrentCentered()
        compose.runOnIdle { index.intValue = 1 }
        compose.onNodeWithTag("previousWord").assertTextContains("将来の")
        compose.onNodeWithTag("currentWord").assertTextContains("目標を")
        assertCurrentCentered()
        compose.runOnIdle { index.intValue = 0 }
        compose.onNodeWithTag("previousWord").assertDoesNotExist()
        assertCurrentCentered()
    }

    @Test fun lastWordHasEmptyRightSlotAndNoDescriptiveLabels() {
        val story = StoryLibrary.firstStory
        compose.setContent { Tea9Theme { WordCarousel(story, story.phrases.lastIndex, 8_000) } }
        compose.onNodeWithTag("nextWord").assertDoesNotExist()
        compose.onNodeWithTag("previousWord").assertTextContains("一歩を")
        compose.onNodeWithText("Meaning").assertDoesNotExist()
        compose.onNodeWithText("Hiragana").assertDoesNotExist()
        compose.onNodeWithText("Waiting for hint…").assertDoesNotExist()
        compose.onNodeWithText("かきとめた。").assertExists()
        assertCurrentCentered()
    }

    private fun assertCurrentCentered() {
        compose.waitForIdle()
        val card = compose.onNodeWithTag("wordCarousel").fetchSemanticsNode().boundsInRoot
        val word = compose.onNodeWithTag("currentWord").fetchSemanticsNode().boundsInRoot
        assertEquals(card.center.x, word.center.x, 1f)
        assertEquals(card.center.y, word.center.y, 1f)
    }
}
