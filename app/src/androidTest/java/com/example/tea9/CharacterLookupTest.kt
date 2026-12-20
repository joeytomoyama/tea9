package com.example.tea9

import androidx.test.platform.app.InstrumentationRegistry
import com.example.tea9.practice.CharacterLookup
import com.example.tea9.practice.StoryLibrary
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CharacterLookupTest {
    @Test fun resolvesAKanjiOutsideTheCuratedIntroductionInventoryFromAppAssets() {
        val assets = InstrumentationRegistry.getInstrumentation().targetContext.assets
        val entry = requireNotNull(CharacterLookup.load(assets).find("揃"))

        assertEquals("揃", entry.character)
        assertEquals(listOf("be complete", "uniform", "all present"), entry.meanings)
        assertEquals(listOf("セン"), entry.onReadings)
        assertEquals(listOf("そろ.える", "そろ.う", "そろ.い", "き.る"), entry.kunReadings)
        assertEquals("手", entry.radical)
        assertEquals(12, entry.strokeCount)
    }

    @Test fun everyJapaneseStoryKanjiHasAnOfflineEntry() {
        val assets = InstrumentationRegistry.getInstrumentation().targetContext.assets
        val dictionary = CharacterLookup.load(assets)
        val storyText = StoryLibrary.stories.joinToString("") { it.text }
        val kanji = storyText.codePoints().toArray().distinct().filter {
            Character.UnicodeScript.of(it) == Character.UnicodeScript.HAN &&
                Character.getType(it) == Character.OTHER_LETTER.toInt()
        }

        assertTrue("Japanese stories have kanji", kanji.isNotEmpty())
        for (codePoint in kanji) {
            val character = String(Character.toChars(codePoint))
            assertTrue("$character can be tapped", CharacterLookup.isKanji(codePoint))
            val entry = requireNotNull(dictionary.find(character)) { "Missing lookup for $character" }
            assertTrue("$character has an English meaning", entry.meanings.isNotEmpty())
            assertTrue("$character has a reading", entry.onReadings.isNotEmpty() || entry.kunReadings.isNotEmpty())
            assertTrue("$character has radical and stroke information", entry.radical.isNotEmpty() && entry.strokeCount > 0)
        }
    }

    @Test fun lookupDistinguishesKanjiFromKanaAndPunctuation() {
        val assets = InstrumentationRegistry.getInstrumentation().targetContext.assets
        val dictionary = CharacterLookup.load(assets)

        for (character in listOf("か", "カ", "、", "々")) {
            assertFalse(CharacterLookup.isKanji(character.codePointAt(0)))
            assertNull(dictionary.find(character))
        }
        assertTrue(CharacterLookup.isKanji("𠮟".codePointAt(0)))
        assertEquals("𠮟", dictionary.find("𠮟")?.character)
    }
}
