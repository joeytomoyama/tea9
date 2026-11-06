package com.example.tea9

import androidx.test.platform.app.InstrumentationRegistry
import com.example.tea9.data.Tea9Database
import com.example.tea9.practice.TestResult
import org.junit.Assert.*
import org.junit.Test

class Tea9DatabaseTest {
    @Test fun recallPointsPersistWithoutDuplicatesAndRestartKeepsThem() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "recall-points-check.db"
        context.deleteDatabase(name)
        val reward = com.example.tea9.practice.RecallReward("early-word", "a-small-step", 0, 123)
        Tea9Database(context, name).use { db ->
            db.saveProgress("a-small-step", 1, reward)
            db.saveProgress("a-small-step", 1, reward)
            assertEquals(1L, db.points())
            assertEquals(1, db.bookmarks()["a-small-step"])
        }
        Tea9Database(context, name).use { db ->
            assertEquals(1L, db.points())
            db.saveProgress("a-small-step", 0, null)
            assertEquals(1L, db.points())
            assertTrue(db.tests().isEmpty())
        }
        context.deleteDatabase(name)
    }

    @Test fun versionOneBookmarksMoveToTheSameTextBoundaryAndHistoryIsRetained() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "chunk-upgrade-check.db"
        context.deleteDatabase(name)
        context.openOrCreateDatabase(name, android.content.Context.MODE_PRIVATE, null).use { db ->
            db.execSQL("CREATE TABLE bookmarks (story_id TEXT PRIMARY KEY, phrase_index INTEGER NOT NULL)")
            db.execSQL("CREATE TABLE tests (token TEXT PRIMARY KEY, story_id TEXT NOT NULL, completed_at INTEGER NOT NULL, characters INTEGER NOT NULL, mistakes INTEGER NOT NULL)")
            db.execSQL("INSERT INTO bookmarks VALUES ('a-small-step', 3), ('old-letter', 28), ('after-the-rain', 0)")
            db.execSQL("INSERT INTO tests VALUES ('before-split', 'a-small-step', 123, 86, 2)")
            db.version = 1
        }
        repeat(2) { // Reopening must not migrate bookmarks a second time.
            Tea9Database(context, name).use { db ->
                assertEquals(0L, db.points())
                assertEquals(4, db.bookmarks()["a-small-step"])
                assertEquals(com.example.tea9.practice.StoryLibrary.find("old-letter").phrases.size, db.bookmarks()["old-letter"])
                assertEquals(0, db.bookmarks()["after-the-rain"])
                assertEquals(listOf(TestResult("before-split", "a-small-step", 123, 86, 2)), db.tests())
            }
        }
        context.deleteDatabase(name)
    }

    @Test fun bookmarksAndUniqueResultsSurviveReopeningAndRestart() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "persistence-check.db"
        context.deleteDatabase(name)
        val result = TestResult("one-attempt", "a-small-step", 123, 86, 2)
        Tea9Database(context, name).use { db ->
            db.saveBookmark("a-small-step", 15)
            db.saveBookmark("old-letter", 7)
            db.saveResult(result)
            db.saveResult(result)
        }
        Tea9Database(context, name).use { db ->
            assertEquals(15, db.bookmarks()["a-small-step"])
            assertEquals(7, db.bookmarks()["old-letter"])
            assertEquals(listOf(result), db.tests())
            db.saveBookmark("a-small-step", 0)
            assertEquals(0, db.bookmarks()["a-small-step"])
            assertEquals(listOf(result), db.tests())
        }
        context.deleteDatabase(name)
    }
}
