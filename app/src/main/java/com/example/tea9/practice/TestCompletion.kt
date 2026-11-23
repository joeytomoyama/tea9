package com.example.tea9.practice

/** A completion remains inspectable even as typing continues or another test starts. */
data class TestCompletion(val result: TestResult, val isPersonalBest: Boolean) {
    val message: String get() = "${result.cpm} CPM · " + if (isPersonalBest) "New personal best" else "Test complete"
    companion object {
        fun from(result: TestResult, history: List<TestResult>): TestCompletion {
            val sameLanguage = history.filter { StudyLanguage.forStoryId(it.storyId) == StudyLanguage.forStoryId(result.storyId) }
            return TestCompletion(result, sameLanguage.isEmpty() || result.cpm > sameLanguage.maxOf { it.cpm })
        }
    }
}
