package com.example.tea9.practice

import org.junit.Assert.*
import org.junit.Test

class TypingSessionTest {
    private val story = StoryLibrary.firstStory

    @Test fun lookupAheadPausesPassCpmWhileTheCurrentHintContinuesAndReducesTheFutureChunkBonus() {
        val short = StoryPhrase("雨。", "あめ。", "rain")
        val long = StoryPhrase("抱えた", "かかえた", "held")
        val session = TypingSession(story.copy(phrases = listOf(short, long)))

        assertTrue(session.openLookup(1, "抱", 1_000))
        assertEquals(0, session.index)
        assertEquals(6_500L, session.hintElapsed(6_500))
        session.dismissLookup(7_000)
        assertTrue(session.accept(8_000))
        assertNull(session.lastBonusTier)
        assertTrue(session.accept(9_000))
        assertEquals(1, session.passResult!!.score)
        assertEquals(120, session.passResult!!.cpm)
    }

    @Test fun compositionClosesLookupAndResumesPassCpmWithoutConfirmingAChunk() {
        val sample = story.copy(phrases = listOf(StoryPhrase("雨", "あめ", "rain")))
        val session = TypingSession(sample)
        assertTrue(session.openLookup(0, "雨", 1_000))

        session.inputChanged(3_000, "あ", "あ")
        assertNotNull(session.lookup)
        session.inputChanged(4_000, "あ", "あ", compositionChanged = true)
        assertNull(session.lookup)
        assertEquals(0, session.index)
        assertEquals(0, session.progressAt(4_000).pass!!.confirmedKana)

        assertTrue(session.accept(5_000))
        assertEquals(1, session.passResult!!.score)
        assertEquals(60, session.passResult!!.cpm)
    }

    @Test fun idleAndTimeAwayDoNotCountAndCompositionResumesWithoutConfirming() {
        val short = StoryPhrase("居場所", "いばしょ", "whereabouts")
        val long = StoryPhrase("抱えた", "かかえた", "held")
        val sample = story.copy(phrases = listOf(short, long))
        val session = TypingSession(sample)

        assertTrue(TypingRules.matches("居場所", short))
        assertTrue(session.accept(1_000))
        session.inputChanged(8_000, "", "か", compositionChanged = true)
        assertEquals(1, session.index)
        session.setPracticeAvailability(9_500, visible = false)
        val saved = session.progressAt(20_000)
        assertEquals(4, saved.pass!!.confirmedKana)
        assertEquals(2, saved.pass.score)

        val resumed = TypingSession(sample, saved, 100_000)
        assertEquals(8_500L, resumed.hintElapsed(100_000))
        assertTrue(TypingRules.matches("かかえた", long))
        assertTrue(resumed.accept(101_000))
        assertEquals(3, resumed.passResult!!.score)
        assertEquals(64, resumed.passResult!!.cpm)
    }

    @Test fun legacyPartialPassPreservesProgressAndNextFullPassEarnsItsOwnResult() {
        val sample = story.copy(phrases = story.phrases.take(2))
        val session = TypingSession(sample, StoryProgress(index = 1, completedPasses = 3))

        assertTrue(session.accept(1_000))
        assertEquals(4, session.completedPasses)
        assertNull(session.passResult)
        session.continueWith(sample, 1_000)
        assertTrue(session.accept(2_000))
        assertTrue(session.accept(3_000))
        assertEquals(5, session.completedPasses)
        assertEquals(4, session.passResult!!.score)
    }

    @Test fun reopeningKeepsLookaheadAssistanceAndReviewPreservesAnEarnedChunkBonus() {
        val sample = story.copy(phrases = listOf(
            StoryPhrase("雨。", "あめ。", "rain"), StoryPhrase("傘。", "かさ。", "umbrella"),
        ))
        val session = TypingSession(sample)
        session.browse(1, 200)
        assertEquals(1, session.browseIndex)
        assertTrue(session.openLookup(1, "傘", 300))
        session.dismissLookup(400)
        assertTrue(session.accept(500))
        assertTrue(session.openLookup(0, "雨", 600))
        session.setPracticeAvailability(700, visible = false)
        val saved = session.progressAt(900)

        val resumed = TypingSession(sample, saved, 20_000)
        assertNull(resumed.lookup)
        assertTrue(resumed.accept(20_500))
        assertEquals(3, resumed.passResult!!.score)
    }

    @Test fun togglingMidStoryArmsUntilNewInputAndRearmingWaitsAgain() {
        val session = TypingSession(story, StoryProgress(index = 10), 100)
        session.toggle()
        session.tick(90_000, 123)
        assertEquals(10, session.index)
        assertEquals(60_000L, session.remaining(90_000))
        assertNull(session.result)
        session.inputChanged(100_000, "", "も")
        assertEquals(59_000L, session.remaining(101_000))
        session.toggle()
        assertFalse(session.timed)
        session.toggle()
        session.tick(200_000, 999)
        assertEquals(60_000L, session.remaining(200_000))
        assertNull(session.result)
    }

    @Test fun deletingExistingDraftOrUpdatingCompositionOnlyDoesNotStartCountdown() {
        val session = TypingSession(story)
        session.toggle()
        session.inputChanged(100, "しょ", "しょ") // Selection or composition span only.
        session.inputChanged(200, "しょ", "し")
        session.inputChanged(300, "し", "")
        session.tick(90_000, 123)
        assertEquals(60_000L, session.remaining(90_000))
        assertNull(session.result)
        session.inputChanged(100_000, "", "しょうらいの")
        session.accept(101_000)
        session.tick(160_000, 456)
        assertEquals("しょうらいの".length, session.result!!.characters)
    }

    @Test fun timerContinuesAfterDraftIsClearedOnceTypingHasStarted() {
        val session = TypingSession(story)
        session.toggle()
        session.inputChanged(1_000, "", "し") // Japanese composition begins, before confirmation.
        session.inputChanged(2_000, "し", "")
        assertEquals(59_000L, session.remaining(2_000))
        session.tick(61_000, 123)
        assertEquals(0, session.result!!.characters)
    }

    @Test fun onlyFullMinuteProducesResultAndNeverDuplicatesIt() {
        val session = TypingSession(story, now = 1_000)
        session.toggle()
        session.inputChanged(1_000, "", "あ")
        session.accept(2_000)
        session.tick(60_999, 123)
        assertNull(session.result)
        session.tick(61_000, 456)
        val result = session.result!!
        assertEquals("しょうらいの".length, result.cpm)
        assertEquals(456L, result.completedAt)
        assertFalse(session.timed)
        session.tick(100_000, 789)
        assertEquals(result, session.result)
        assertTrue(session.accept(100_001))
        assertEquals(result, session.result) // Further typing is free, not part of the completed score.
    }

    @Test fun mistakesBeforeTheFirstNewInputAreNotIncludedInTheTest() {
        val session = TypingSession(story)
        session.toggle()
        session.mistake()
        session.inputChanged(1_000, "", "し")
        session.mistake()
        session.tick(61_000, 123)
        assertEquals(1, session.result!!.mistakes)
    }

    @Test fun storyBoundaryPreservesTheMinuteAndCountsBothStories() {
        val session = TypingSession(story, StoryProgress(index = story.phrases.lastIndex))
        val next = StoryLibrary.stories.first { it.difficulty == story.difficulty && it.id != story.id }
        session.toggle()
        session.inputChanged(1_000, "", "あ")
        session.accept(1_100)
        assertTrue(session.finished)
        assertTrue(session.timed)
        assertNull(session.notice)
        session.continueWith(next, 1_100)
        assertEquals(59_900L, session.remaining(1_100))
        session.accept(2_000)
        session.mistake()
        session.tick(61_000, 999)
        val result = session.result!!
        assertEquals(story.id, result.storyId)
        assertEquals(story.phrases.last().reading.count { it.isLetter() } +
            next.phrases.first().reading.count { it.isLetter() }, result.cpm)
        assertEquals(1, result.mistakes)
        assertFalse(session.timed)
        assertTrue(session.accept(61_001))
        assertEquals(result, session.result)
    }

    @Test fun preExistingDraftIsExcludedOnceEvenWhenTheMinuteCrossesStories() {
        val session = TypingSession(story, StoryProgress(index = story.phrases.lastIndex))
        val next = StoryLibrary.stories.first { it.difficulty == story.difficulty && it.id != story.id }
        session.toggle()
        session.inputChanged(0, "か", "かき")
        session.accept(100)
        session.continueWith(next, 100, StoryProgress(index = 3))
        session.accept(200)
        session.tick(60_000, 123)
        assertEquals(next.phrases[3].reading.count { it.isLetter() }, session.result!!.characters)
    }

    @Test fun aCommitAtTheDeadlineCannotAddCharactersBeforeTheNextTick() {
        val session = TypingSession(story)
        session.toggle()
        session.inputChanged(0, "", "あ")
        assertFalse(session.accept(60_000))
        session.tick(60_000, 123)
        assertEquals(0, session.index)
        assertEquals(0, session.result!!.characters)
    }

    @Test fun acceptedWordsAdvanceAndAreCountedOnce() {
        val session = TypingSession(story)
        session.toggle()
        session.inputChanged(0, "", "あ")
        session.accept(10)
        assertEquals(1, session.index)
        session.accept(40)
        session.tick(60_000, 0)
        assertEquals("しょうらいのもくひょうを".length, session.result!!.characters)
    }

    @Test fun textBeforeTheAttemptAndAnExistingDraftAreNotCredited() {
        val session = TypingSession(story, StoryProgress(index = 2))
        session.toggle()
        session.inputChanged(0, "み", "みう")
        session.accept(30) // Partly typed before stopwatch was enabled.
        session.accept(40)
        session.tick(60_000, 0)
        assertEquals(story.phrases[3].reading.count { it.isLetter() }, session.result!!.characters)
    }

    @Test fun turningOffAndRestartingDiscardUnfinishedAttempt() {
        val session = TypingSession(story)
        session.toggle()
        session.inputChanged(0, "", "あ")
        session.accept(10)
        session.toggle()
        session.inputChanged(20, "", "あ")
        session.tick(60_000, 0)
        assertNull(session.result)
        session.toggle()
        session.inputChanged(70_000, "", "あ")
        session.restart(71_000)
        session.tick(200_000, 0)
        assertEquals(0, session.index)
        assertFalse(session.timed)
        assertNull(session.result)
    }

    @Test fun punctuationIsExcludedAndBackgroundElapsedTimeCounts() {
        val session = TypingSession(story, StoryProgress(index = 3))
        session.toggle()
        session.inputChanged(1_000, "", "あ")
        session.accept(2_000)
        session.mistake()
        // No foreground ticks for two minutes.
        session.tick(121_000, 9)
        assertEquals("とき".length, session.result!!.characters)
        assertEquals(1, session.result!!.mistakes)
    }

    @Test fun libraryHasEightyOneOrderedTextsWithUsableReadingsAndMeanings() {
        assertEquals(81, StoryLibrary.stories.size)
        assertEquals(81, StoryLibrary.stories.map { it.id }.toSet().size)
        StoryLibrary.stories.forEach { item ->
            assertTrue(item.phrases.size >= if (item.difficulty == Difficulty.N6) 10 else 20)
            assertTrue(item.text.endsWith("。"))
            item.phrases.forEach { phrase ->
                assertTrue(phrase.meaning.isNotBlank())
                assertTrue(phrase.reading.isNotBlank())
                assertTrue("Non-hiragana reading: ${phrase.reading}", phrase.reading.all { it in '\u3040'..'\u309f' || it in "、。ー「」『』" })
                assertTrue(TypingRules.matches(phrase.reading, phrase))
            }
        }
    }
}
