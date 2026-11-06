package com.example.tea9.practice

import org.junit.Assert.*
import org.junit.Test

class InputNavigationTest {
    private val phrase = StoryPhrase("目標を", "もくひょうを", "a goal")

    @Test fun matchingCompositionDoesNotAdvanceUntilCommitted() {
        assertEquals(InputNavigation.Result.EDITING, InputNavigation.edited("目標を", true, true, phrase))
        assertEquals(InputNavigation.Result.ACCEPTED, InputNavigation.edited("目標を", true, false, phrase))
    }

    @Test fun commitsHiraganaAndDirectKeyboardInput() {
        assertEquals(InputNavigation.Result.ACCEPTED, InputNavigation.edited("もくひょうを", true, false, phrase))
        assertEquals(InputNavigation.Result.EDITING, InputNavigation.edited("も", false, false, phrase))
        assertEquals(InputNavigation.Result.ACCEPTED, InputNavigation.edited("もくひょうを", false, false, phrase))
    }

    @Test fun incorrectCommitStaysOnWordWithoutRejectingCandidateEdits() {
        assertEquals(InputNavigation.Result.EDITING, InputNavigation.edited("木曜を", true, true, phrase))
        assertEquals(InputNavigation.Result.INCORRECT, InputNavigation.edited("木曜を", true, false, phrase))
        assertEquals(InputNavigation.Result.EDITING, InputNavigation.edited("", true, false, phrase))
    }

}
