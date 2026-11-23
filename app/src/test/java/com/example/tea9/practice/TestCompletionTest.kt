package com.example.tea9.practice

import org.junit.Assert.*
import org.junit.Test

class TestCompletionTest {
    private fun score(cpm: Int) = TestResult("id-$cpm", "a-small-step", 100, cpm, 0)
    @Test fun firstTestIsAPersonalBestButTiesAreNotNewRecords() {
        assertTrue(TestCompletion.from(score(0), emptyList()).isPersonalBest)
        val history = listOf(score(50), score(90), score(75))
        assertFalse(TestCompletion.from(score(90), history).isPersonalBest)
        assertFalse(TestCompletion.from(score(80), history).isPersonalBest)
        val record = TestCompletion.from(score(91), history)
        assertTrue(record.isPersonalBest)
        assertEquals("91 CPM · New personal best", record.message)
        assertEquals("80 CPM · Test complete", TestCompletion.from(score(80), history).message)
    }
}
