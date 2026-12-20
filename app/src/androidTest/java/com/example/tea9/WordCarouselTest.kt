package com.example.tea9

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.dp
import com.example.tea9.practice.Story
import com.example.tea9.practice.StoryPhrase
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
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

    @Test fun rendersOnlyTheRevealedHints() {
        val readingVisible = mutableStateOf(false)
        compose.setContent { Tea9Theme { WordCarousel(StoryLibrary.firstStory, 0, true, readingVisible.value) } }
        compose.onNodeWithText("for the future").assertExists()
        compose.onNodeWithText("しょうらいの").assertDoesNotExist()
        compose.runOnIdle { readingVisible.value = true }
        compose.onNodeWithText("しょうらいの").assertExists()
    }

    @Test fun firstWordHasEmptyLeftSlotAndStaysCenteredWhenAdvancingAndResetting() {
        val index = mutableIntStateOf(0)
        compose.setContent { Tea9Theme { WordCarousel(StoryLibrary.firstStory, index.intValue, false, false) } }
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
        compose.setContent { Tea9Theme { WordCarousel(story, story.phrases.lastIndex, true, true) } }
        compose.onNodeWithTag("nextWord").assertDoesNotExist()
        compose.onNodeWithTag("previousWord").assertTextContains("一歩を")
        compose.onNodeWithText("Meaning").assertDoesNotExist()
        compose.onNodeWithText("Hiragana").assertDoesNotExist()
        compose.onNodeWithText("Waiting for hint…").assertDoesNotExist()
        compose.onNodeWithText("かきとめた。").assertExists()
        assertCurrentCentered()
    }

    @Test fun hintsUseFullCardWidthInsteadOfTheCenterWordSlot() {
        val phrase = StoryPhrase("女性に", "にもつをかかえたじょせいに", "the woman carrying luggage")
        val story = Story("hint-width", "", "", listOf(phrase))
        compose.setContent { Tea9Theme { Box(Modifier.width(350.dp)) { WordCarousel(story, 0, true, true) } } }
        val word = compose.onNodeWithTag("currentWord").fetchSemanticsNode().boundsInRoot
        for (tag in listOf("meaningHint", "readingHint")) {
            val hint = compose.onNodeWithTag(tag)
            assertTrue(hint.fetchSemanticsNode().boundsInRoot.width > word.width * 1.8f)
            assertFalse("Hint should fit across the full card: $tag", layout(tag).isLineEllipsized(0))
        }
        assertCurrentCentered()
    }

    @Test fun hintsTruncateOnlyWhenTheyExceedTheFullCardWidth() {
        val phrase = StoryPhrase("女性に", "にもつをかかえたじょせいに".repeat(5), "the woman carrying luggage ".repeat(5))
        val story = Story("hint-overflow", "", "", listOf(phrase))
        compose.setContent { Tea9Theme { Box(Modifier.width(350.dp)) { WordCarousel(story, 0, true, true) } } }
        for (tag in listOf("meaningHint", "readingHint")) {
            assertTrue("Very long hints should ellipsize at the card edge: $tag", layout(tag).isLineEllipsized(0))
        }
    }

    private fun layout(tag: String): TextLayoutResult {
        val results = mutableListOf<TextLayoutResult>()
        compose.onNodeWithTag(tag).performSemanticsAction(SemanticsActions.GetTextLayoutResult) { it(results) }
        return results.single()
    }

    private fun assertCurrentCentered() {
        compose.waitForIdle()
        val card = compose.onNodeWithTag("wordCarousel").fetchSemanticsNode().boundsInRoot
        val word = compose.onNodeWithTag("currentWord").fetchSemanticsNode().boundsInRoot
        assertEquals(card.center.x, word.center.x, 1f)
        assertEquals(card.center.y, word.center.y, 1f)
    }
}
