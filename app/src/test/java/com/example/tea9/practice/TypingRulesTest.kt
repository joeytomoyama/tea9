package com.example.tea9.practice

import org.junit.Assert.*
import org.junit.Test

class TypingRulesTest {
    private val phrase = StoryPhrase("気づいた。", "きづいた。", "realized")

    @Test fun catalogueUsesDifficultyOrderAndExpectedStoryCounts() {
        assertEquals(listOf("Very basic", "N5", "N4", "N3", "N2", "N1"), Difficulty.forLanguage(StudyLanguage.JAPANESE).map { it.label })
        val stories = StoryLibrary.stories
        assertEquals(stories.map { it.difficulty.ordinal }.sorted(), stories.map { it.difficulty.ordinal })
        assertEquals(listOf(10, 12, 12, 18, 17, 12), Difficulty.forLanguage(StudyLanguage.JAPANESE).map { level -> stories.count { it.difficulty == level } })
        assertEquals("はじめまして", stories.first().title)
        val originalIds = setOf("a-small-step", "after-the-rain", "old-letter", "shopping-street", "library-window",
            "small-repair", "by-the-sea", "morning-market", "forgotten-umbrella", "mountain-light", "place-to-belong")
        assertEquals(listOf(10, 12, 12, 12, 12, 12), Difficulty.forLanguage(StudyLanguage.JAPANESE).map { level -> stories.count { it.difficulty == level && it.id !in originalIds } })
    }

    @Test fun veryBasicUsesKanaAndOnlyElementaryKanji() {
        val allowed = "一二三四五六七八九十日月火水木金土山川人口目耳手足上下大小".toSet()
        StoryLibrary.stories.filter { it.difficulty == Difficulty.N6 }.forEach { story ->
            (story.title + story.text).filter { it in '\u4e00'..'\u9fff' }.forEach {
                assertTrue("Unexpected starter kanji in ${story.id}: $it", it in allowed)
            }
            assertTrue("Starter text should be mostly kana: ${story.id}",
                story.text.count { it in '\u4e00'..'\u9fff' } * 10 < story.text.length)
        }
        assertEquals(19, StoryLibrary.find("first-greetings").phrases.size)
        assertEquals("うえに", StoryLibrary.find("desk-things").phrases.first { it.text == "上に" }.reading)
    }

    @Test fun newReadingsMatchContextAndQuotedGreetingsAcceptUnquotedInput() {
        fun reading(id: String, word: String) = StoryLibrary.find(id).phrases.first { it.text == word }.reading
        assertEquals("わたしは", reading("morning-water", "わたしは"))
        assertEquals("にちようびです。", reading("morning-water", "日よう日です。"))
        assertEquals("しちじに", reading("way-to-school", "しちじに"))
        assertEquals("じゅっぷんです。", reading("morning-bakery", "十分です。"))
        assertEquals("からかったですが、", reading("friends-curry", "辛かったですが、"))
        assertEquals("すべはない。", reading("blank-record", "術はない。"))
        assertEquals("いちぎょうだけ", reading("translated-line", "一行だけ"))
        assertEquals("ねんに", reading("library-of-things", "年に"))
        val greeting = StoryLibrary.find("morning-water").phrases.first { it.text == "「おはよう」と" }
        assertTrue(TypingRules.matches("おはようと", greeting))
    }

    @Test fun acceptsWrittenJapaneseAndReadingWithOptionalPunctuation() {
        listOf("気づいた。", "気づいた", "きづいた。", "きづいた", " きづいた ").forEach {
            assertTrue(it, TypingRules.matches(it, phrase))
        }
    }

    @Test fun normalizesCombiningMarksFromKeyboardInput() {
        assertTrue(TypingRules.matches("きつ\u3099いた", phrase))
    }

    @Test fun rejectsPartialWrongAndEmptySubmissions() {
        listOf("", "。", "気づ", "きずいた", "realized", "気づいた。余分").forEach {
            assertFalse(it, TypingRules.matches(it, phrase))
        }
    }

    @Test fun eachPhraseHasAnAcceptedReadingAndMeaning() {
        val story = StoryLibrary.firstStory
        assertTrue(story.phrases.isNotEmpty())
        story.phrases.forEach {
            assertTrue(it.meaning.isNotBlank())
            assertTrue(TypingRules.matches(it.reading, it))
            assertTrue(TypingRules.matches(it.text, it))
        }
        assertEquals("将来の", story.phrases.first().text)
        assertEquals("書き留めた。", story.phrases.last().text)
    }

    @Test fun formatsElapsedTimeAcrossMinuteBoundary() {
        assertEquals("00:00", TypingRules.formatTime(0))
        assertEquals("00:59", TypingRules.formatTime(59_999))
        assertEquals("01:00", TypingRules.formatTime(60_000))
    }
}
