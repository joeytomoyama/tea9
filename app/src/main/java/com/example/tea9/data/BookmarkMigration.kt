package com.example.tea9.data

/** Maps schema-1 phrase bookmarks to the same written-text boundary after the chunk review. */
internal object BookmarkMigration {
    private val version1Boundaries = mapOf(
        "a-small-step" to listOf(0, 1, 2, 4, 5, 6, 7, 8, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32),
        "after-the-rain" to listOf(0, 1, 2, 4, 5, 6, 8, 10, 12, 13, 14, 16, 18, 19, 20, 22, 23, 25, 26, 27, 28, 30, 31, 32, 34, 36, 37, 38),
        "old-letter" to listOf(0, 1, 2, 3, 5, 7, 8, 9, 11, 12, 13, 14, 15, 16, 18, 20, 22, 23, 25, 26, 27, 28, 30, 31, 33, 34, 35, 36, 37),
        "shopping-street" to listOf(0, 1, 2, 4, 5, 7, 8, 9, 11, 12, 13, 14, 15, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 29, 30, 32, 33),
        "library-window" to listOf(0, 1, 2, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 15, 16, 17, 19, 20, 21, 23, 24, 26, 28, 30, 31, 33, 35, 36),
        "small-repair" to listOf(0, 1, 2, 3, 4, 6, 7, 8, 9, 11, 12, 14, 16, 17, 18, 20, 22, 24, 25, 27, 29, 30, 31, 33, 35, 36),
        "by-the-sea" to listOf(0, 2, 3, 5, 6, 8, 9, 11, 12, 13, 15, 16, 17, 18, 19, 20, 21, 22, 24, 25, 27, 29, 30, 33, 35, 36),
        "morning-market" to listOf(0, 2, 5, 6, 7, 8, 9, 10, 12, 13, 15, 18, 19, 20, 21, 22, 24, 26, 27, 28, 29, 31, 32, 34, 35, 37, 39, 40),
        "forgotten-umbrella" to listOf(0, 1, 3, 5, 6, 7, 9, 10, 11, 12, 14, 15, 18, 19, 20, 22, 23, 24, 25, 27, 28, 30, 31, 33, 35, 36, 37, 38),
        "mountain-light" to listOf(0, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 15, 16, 17, 18, 20, 21, 22, 24, 25, 26, 28, 30, 31, 32, 33, 35, 36),
        "place-to-belong" to listOf(0, 2, 3, 4, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 18, 19, 21, 22, 24, 25, 27, 28, 29, 30, 31, 32, 33, 34, 35),
    )

    fun fromVersion1(storyId: String, oldIndex: Int): Int {
        val boundaries = version1Boundaries[storyId] ?: return oldIndex
        return boundaries[oldIndex.coerceIn(0, boundaries.lastIndex)]
    }
}
