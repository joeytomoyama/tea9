package com.example.tea9.practice

import org.junit.Assert.*
import org.junit.Test

class MandarinTest {
    @Test fun nineModernLevelsContainThreeDistinctTextsEach() {
        val levels = Difficulty.forLanguage(StudyLanguage.MANDARIN)
        assertEquals(listOf("Very basic") + (1..9).map { "HSK $it" }, levels.map { it.label })
        assertEquals(List(10) { 3 }, levels.map { level -> StoryLibrary.chinese.count { it.difficulty == level } })
        val all = StoryLibrary.stories + StoryLibrary.chinese
        assertEquals(111, all.size)
        assertEquals(111, all.map { it.id }.toSet().size)
        assertEquals(30, StoryLibrary.chinese.map { it.text }.toSet().size)
        assertEquals(StoryLibrary.chinese.map { it.difficulty.ordinal }.sorted(), StoryLibrary.chinese.map { it.difficulty.ordinal })
        StoryLibrary.chinese.forEach { story ->
            assertTrue(story.id.startsWith("zh-"))
            assertEquals(story, StoryLibrary.find(story.id))
            assertTrue(story.text.length >= if (story.difficulty == Difficulty.ZH_BASIC) 40 else 150)
            assertTrue(story.phrases.size >= if (story.difficulty == Difficulty.ZH_BASIC) 15 else 40)
            story.phrases.forEach {
                assertTrue(it.meaning.isNotBlank())
                assertTrue(it.reading.any { c -> c.isLetter() })
                assertFalse(it.reading.any { c -> Character.UnicodeScript.of(c.code) == Character.UnicodeScript.HAN })
                assertTrue(TypingRules.matches(it.text, it, StudyLanguage.MANDARIN))
            }
        }
    }

    @Test fun readingsResolveContextualPolyphonicAndNeutralTones() {
        fun reading(id: String, text: String) = StoryLibrary.find(id).phrases.first { it.text == text }.reading
        assertEquals("gān de", reading("zh-wind-clothes", "干得"))
        assertEquals("hěn cháng de", reading("zh-bicycle-invitation", "很长的"))
        assertEquals("zhòng yī kē shù", reading("zh-city-trees", "种一棵树"))
        assertEquals("jiāo wǒ", reading("zh-moon-letter", "教我"))
        assertEquals("dōng xi。", reading("zh-new-neighbor", "东西。"))
    }

    @Test fun chineseCommitsMatchCharactersAndOptionalPunctuationButNotPinyin() {
        val phrase = StoryPhrase("“你好！”", "nǐ hǎo", "hello")
        for (text in listOf("你好", "你好!", "“你好！”", " 你好！ "))
            assertTrue(text, TypingRules.matches(text, phrase, StudyLanguage.MANDARIN))
        for (text in listOf("nihao", "nǐ hǎo", "你", "您好", "！"))
            assertFalse(text, TypingRules.matches(text, phrase, StudyLanguage.MANDARIN))
    }

    @Test fun chineseCompositionDoesNotAdvanceBeforeCandidateCommit() {
        val phrase = StoryPhrase("学校", "xué xiào", "school")
        assertEquals(InputNavigation.Result.EDITING, InputNavigation.edited("学校", true, true, phrase, StudyLanguage.MANDARIN))
        assertEquals(InputNavigation.Result.ACCEPTED, InputNavigation.edited("学校", true, false, phrase, StudyLanguage.MANDARIN))
        assertEquals(InputNavigation.Result.EDITING, InputNavigation.edited("学", false, false, phrase, StudyLanguage.MANDARIN))
        assertEquals(InputNavigation.Result.INCORRECT, InputNavigation.edited("xuexiao", true, false, phrase, StudyLanguage.MANDARIN))
    }

    @Test fun minuteSpansChineseStoriesAndCountsHanziInsteadOfPinyinLetters() {
        val phrase = StoryPhrase("学校，", "xué xiào", "school")
        val a = Story("zh-a", "", "", listOf(phrase), Difficulty.HSK1)
        val b = a.copy(id = "zh-b")
        val session = TypingSession(a)
        session.toggle()
        assertEquals(TEST_DURATION_MS, session.remaining(10_000))
        session.inputChanged(10_000, "", "x")
        assertTrue(session.accept(11_000))
        session.continueWith(b, 11_000)
        assertTrue(session.accept(12_000))
        session.tick(70_000, 1)
        assertEquals(4, session.result!!.cpm)
        assertEquals("zh-a", session.result!!.storyId)
        assertEquals(7, StudyLanguage.JAPANESE.score(phrase))
    }

    @Test(expected = IllegalArgumentException::class) fun automaticProgressionCannotMixLearningLanguages() {
        val a = StoryLibrary.chinese.first()
        val session = TypingSession(a, StoryProgress(index = a.phrases.size))
        session.continueWith(StoryLibrary.firstStory, 1)
    }

    @Test fun personalBestsAreIndependentPerLanguageAndTiesAreNotRecords() {
        fun result(id: String, cpm: Int) = TestResult(id, id, 1, cpm, 0)
        val japanese = result("a-small-step", 300)
        val chinese = result("zh-new-neighbor", 50)
        assertTrue(TestCompletion.from(chinese, listOf(japanese)).isPersonalBest)
        assertFalse(TestCompletion.from(chinese.copy(token = "tie"), listOf(japanese, chinese)).isPersonalBest)
        assertTrue(TestCompletion.from(chinese.copy(characters = 51), listOf(japanese, chinese)).isPersonalBest)
    }
}
