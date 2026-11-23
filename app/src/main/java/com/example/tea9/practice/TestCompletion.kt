package com.example.tea9.practice

/** A completion remains inspectable even as typing continues or another test starts. */
data class TestCompletion(val result: TestResult, val isPersonalBest: Boolean) {
    val message: String get() = "${result.cpm} CPM · " + if (isPersonalBest) "New personal best" else "Test complete"
    companion object {
        fun from(result: TestResult, history: List<TestResult>): TestCompletion {
            val group = history.filter { it.sameGroup(result) }
            return TestCompletion(result, group.isEmpty() || result.cpm > group.maxOf { it.cpm })
        }
    }
}
