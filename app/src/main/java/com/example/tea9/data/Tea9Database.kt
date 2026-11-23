package com.example.tea9.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.tea9.practice.TestResult
import com.example.tea9.practice.RecallReward
import com.example.tea9.practice.StoryProgress
import com.example.tea9.practice.StoryLibrary
import com.example.tea9.practice.Difficulty
import com.example.tea9.practice.StudyLanguage

/** Device-local data. No account, network, or fabricated sample history. */
class Tea9Database(context: Context, name: String = "tea9.db") : SQLiteOpenHelper(context, name, null, 4) {
    private fun createRewards(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE recall_rewards (token TEXT PRIMARY KEY, story_id TEXT NOT NULL, phrase_index INTEGER NOT NULL, earned_at INTEGER NOT NULL)")
    }
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE bookmarks (story_id TEXT PRIMARY KEY, phrase_index INTEGER NOT NULL, completed_passes INTEGER NOT NULL)")
        db.execSQL("CREATE TABLE tests (token TEXT PRIMARY KEY, story_id TEXT NOT NULL, completed_at INTEGER NOT NULL, characters INTEGER NOT NULL, mistakes INTEGER NOT NULL, difficulty TEXT NOT NULL, language TEXT NOT NULL)")
        createRewards(db)
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 4) {
            db.execSQL("ALTER TABLE bookmarks ADD COLUMN completed_passes INTEGER NOT NULL DEFAULT 0")
            db.execSQL("ALTER TABLE tests ADD COLUMN difficulty TEXT NOT NULL DEFAULT 'N2'")
            db.execSQL("ALTER TABLE tests ADD COLUMN language TEXT NOT NULL DEFAULT 'JAPANESE'")
        }
        if (oldVersion < 3) createRewards(db)
        if (oldVersion < 2) {
            // Splitting phrases must not move a reader backwards or lose completed progress.
            val previous = buildList {
                db.rawQuery("SELECT story_id, phrase_index FROM bookmarks", null).use { cursor ->
                    while (cursor.moveToNext()) add(cursor.getString(0) to cursor.getInt(1))
                }
            }
            for ((storyId, oldIndex) in previous) {
                db.update("bookmarks", ContentValues().apply {
                    put("phrase_index", BookmarkMigration.fromVersion1(storyId, oldIndex))
                }, "story_id = ?", arrayOf(storyId))
            }
        }
    }

    fun progress(): Map<String, StoryProgress> = buildMap {
        readableDatabase.rawQuery("SELECT story_id, phrase_index, completed_passes FROM bookmarks", null).use { cursor ->
            while (cursor.moveToNext()) put(cursor.getString(0), StoryProgress(cursor.getInt(1), cursor.getInt(2)))
        }
    }

    fun points(): Long = readableDatabase.rawQuery("SELECT COUNT(*) FROM recall_rewards", null).use {
        it.moveToFirst(); it.getLong(0)
    }

    /** A point and the completed-word bookmark survive together, including repeated writes. */
    fun saveProgress(storyId: String, index: Int, reward: RecallReward?, completedPasses: Int = 0) {
        val db = writableDatabase
        db.beginTransaction()
        try {
            saveBookmark(storyId, index, completedPasses)
            reward?.let {
                db.insertWithOnConflict("recall_rewards", null, ContentValues().apply {
                    put("token", it.token); put("story_id", it.storyId)
                    put("phrase_index", it.phraseIndex); put("earned_at", it.earnedAt)
                }, SQLiteDatabase.CONFLICT_IGNORE)
            }
            db.setTransactionSuccessful()
        } finally { db.endTransaction() }
    }

    fun bookmarks(): Map<String, Int> = buildMap {
        readableDatabase.query("bookmarks", null, null, null, null, null, null).use { cursor ->
            while (cursor.moveToNext()) put(cursor.getString(0), cursor.getInt(1))
        }
    }

    fun saveBookmark(storyId: String, index: Int, completedPasses: Int = if (index >= StoryLibrary.find(storyId).phrases.size) 1 else 0) {
        writableDatabase.insertWithOnConflict("bookmarks", null, ContentValues().apply {
            put("story_id", storyId); put("phrase_index", index); put("completed_passes", completedPasses)
        }, SQLiteDatabase.CONFLICT_REPLACE)
    }

    fun saveResult(result: TestResult) {
        // Unique attempt tokens prevent duplicate history after recomposition or recreation.
        writableDatabase.insertWithOnConflict("tests", null, ContentValues().apply {
            put("token", result.token); put("story_id", result.storyId)
            put("completed_at", result.completedAt); put("characters", result.characters)
            put("mistakes", result.mistakes)
            put("difficulty", result.difficulty.name); put("language", result.language.name)
        }, SQLiteDatabase.CONFLICT_IGNORE)
        // TODO: Sync completed attempts through the NativeFingers repository when available.
    }

    fun tests(): List<TestResult> = buildList {
        readableDatabase.query("tests", null, null, null, null, null, "completed_at ASC, rowid ASC").use { cursor ->
            while (cursor.moveToNext()) add(TestResult(
                cursor.getString(0), cursor.getString(1), cursor.getLong(2), cursor.getInt(3), cursor.getInt(4),
                Difficulty.valueOf(cursor.getString(5)), StudyLanguage.valueOf(cursor.getString(6))
            ))
        }
    }
}
