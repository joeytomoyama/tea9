package com.example.tea9

import androidx.test.platform.app.InstrumentationRegistry
import com.example.tea9.data.Tea9Database
import com.example.tea9.practice.PassCheckpoint
import com.example.tea9.practice.PassResult
import com.example.tea9.practice.RecallReward
import com.example.tea9.practice.StoryProgress
import com.example.tea9.practice.TestResult
import org.junit.Assert.*
import org.junit.Test

class Tea9DatabaseTest {
    @Test fun passCheckpointAndResultsSurviveReopeningAndDuplicateCompletionCannotUndoRestart() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "story-pass-check.db"
        val storyId = "a-small-step"
        val firstPass = PassResult("first", storyId, 5, 65)
        val replay = PassResult("replay", storyId, 3, 73)
        val checkpoint = StoryProgress(2, 0, PassCheckpoint("first", 3, 7, 4500, 1700, setOf(2, 4)))
        context.deleteDatabase(name)
        try {
            Tea9Database(context, name).use { db ->
                db.saveProgress("zh-intro", 1, RecallReward("older", "zh-intro", 0, 123))
                db.saveProgress(storyId, checkpoint)
                assertEquals(1L, db.points())
            }
            Tea9Database(context, name).use { db ->
                assertEquals(checkpoint, db.progress()[storyId])
                db.savePassResult(firstPass, StoryProgress(32, 1))
                db.savePassResult(replay, StoryProgress(32, 2))
                db.saveProgress(storyId, StoryProgress())
                db.savePassResult(firstPass, StoryProgress(32, 1))
            }
            Tea9Database(context, name).use { db ->
                assertEquals(9L, db.points())
                assertEquals(StoryProgress(), db.progress()[storyId])
                assertEquals(listOf(firstPass, replay), db.passResults())
                assertEquals(mapOf(storyId to 5), db.passBestScores())
            }
        } finally {
            context.deleteDatabase(name)
        }
    }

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

    @Test fun versionFourUpgradeRetainsPartialProgressAndPreviousLifetimePoints() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "story-pass-upgrade.db"
        context.deleteDatabase(name)
        try {
            context.openOrCreateDatabase(name, android.content.Context.MODE_PRIVATE, null).use { db ->
                db.execSQL("CREATE TABLE bookmarks (story_id TEXT PRIMARY KEY, phrase_index INTEGER NOT NULL, completed_passes INTEGER NOT NULL)")
                db.execSQL("CREATE TABLE tests (token TEXT PRIMARY KEY, story_id TEXT NOT NULL, completed_at INTEGER NOT NULL, characters INTEGER NOT NULL, mistakes INTEGER NOT NULL, difficulty TEXT NOT NULL, language TEXT NOT NULL)")
                db.execSQL("CREATE TABLE recall_rewards (token TEXT PRIMARY KEY, story_id TEXT NOT NULL, phrase_index INTEGER NOT NULL, earned_at INTEGER NOT NULL)")
                db.execSQL("INSERT INTO bookmarks VALUES ('a-small-step', 3, 2)")
                db.execSQL("INSERT INTO bookmarks VALUES ('old-letter', 37, 0), ('after-the-rain', 38, 2), ('unknown-story', 37, 0)")
                db.execSQL("INSERT INTO recall_rewards VALUES ('before-pass', 'a-small-step', 2, 123)")
                db.execSQL("INSERT INTO tests VALUES ('one-minute', 'a-small-step', 456, 86, 2, 'N2', 'JAPANESE')")
                db.version = 4
            }
            Tea9Database(context, name).use { db ->
                assertEquals(StoryProgress(3, 2), db.progress()["a-small-step"])
                assertEquals(StoryProgress(37, 1), db.progress()["old-letter"])
                assertEquals(StoryProgress(38, 2), db.progress()["after-the-rain"])
                assertEquals(StoryProgress(37, 0), db.progress()["unknown-story"])
                assertEquals(1L, db.points())
                assertEquals(listOf(TestResult("one-minute", "a-small-step", 456, 86, 2)), db.tests())
                assertTrue(db.passResults().isEmpty())
            }
        } finally {
            context.deleteDatabase(name)
        }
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
                assertEquals(StoryProgress(37, 1), db.progress()["old-letter"])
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
