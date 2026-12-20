package com.example.tea9.data

import android.content.ContentValues
import android.content.Context
import android.database.DatabaseUtils
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import androidx.core.database.sqlite.transaction
import com.example.tea9.practice.PassCheckpoint
import com.example.tea9.practice.PassResult
import com.example.tea9.practice.TestResult
import com.example.tea9.practice.RecallReward
import com.example.tea9.practice.StoryProgress
import com.example.tea9.practice.StoryLibrary
import com.example.tea9.practice.Difficulty
import com.example.tea9.practice.StudyLanguage

/** Device-local data. No account, network, or fabricated sample history. */
class Tea9Database(context: Context, name: String = "tea9.db") : SQLiteOpenHelper(context, name, null, 5) {
    private fun createRewards(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE recall_rewards (token TEXT PRIMARY KEY, story_id TEXT NOT NULL, phrase_index INTEGER NOT NULL, earned_at INTEGER NOT NULL)")
    }

    private fun createPassTables(db: SQLiteDatabase) {
        db.execSQL(
            """CREATE TABLE pass_checkpoints (
                story_id TEXT PRIMARY KEY, token TEXT NOT NULL, score INTEGER,
                confirmed_kana INTEGER NOT NULL, active_millis INTEGER NOT NULL,
                hint_elapsed INTEGER NOT NULL, assisted_indices TEXT NOT NULL
            )""",
        )
        db.execSQL(
            """CREATE TABLE pass_results (
                token TEXT PRIMARY KEY, story_id TEXT NOT NULL, score INTEGER NOT NULL, cpm INTEGER NOT NULL
            )""",
        )
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE bookmarks (story_id TEXT PRIMARY KEY, phrase_index INTEGER NOT NULL, completed_passes INTEGER NOT NULL)")
        db.execSQL("CREATE TABLE tests (token TEXT PRIMARY KEY, story_id TEXT NOT NULL, completed_at INTEGER NOT NULL, characters INTEGER NOT NULL, mistakes INTEGER NOT NULL, difficulty TEXT NOT NULL, language TEXT NOT NULL)")
        createRewards(db)
        createPassTables(db)
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 5) createPassTables(db)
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
        if (oldVersion < 5) {
            // A legacy terminal bookmark proves one completed pass even if schema 4 defaulted its count to zero.
            for (story in StoryLibrary.stories) {
                db.execSQL(
                    "UPDATE bookmarks SET completed_passes = 1 WHERE story_id = ? AND phrase_index = ? AND completed_passes = 0",
                    arrayOf<Any>(story.id, story.phrases.size),
                )
            }
        }
    }

    fun progress(): Map<String, StoryProgress> = buildMap {
        readableDatabase.rawQuery(
            """SELECT b.story_id, b.phrase_index, b.completed_passes, p.token, p.score,
                p.confirmed_kana, p.active_millis, p.hint_elapsed, p.assisted_indices
                FROM bookmarks b LEFT JOIN pass_checkpoints p ON b.story_id = p.story_id""",
            null,
        ).use { cursor ->
            while (cursor.moveToNext()) {
                val checkpoint = if (cursor.isNull(3)) null else PassCheckpoint(
                    token = cursor.getString(3),
                    score = if (cursor.isNull(4)) null else cursor.getInt(4),
                    confirmedKana = cursor.getInt(5),
                    activeMillis = cursor.getLong(6),
                    hintElapsed = cursor.getLong(7),
                    assistedIndices = cursor.getString(8).split(',').mapNotNull { it.toIntOrNull() }.toSet(),
                )
                put(cursor.getString(0), StoryProgress(cursor.getInt(1), cursor.getInt(2), checkpoint))
            }
        }
    }

    fun points(): Long = readableDatabase.rawQuery(
        "SELECT (SELECT COUNT(*) FROM recall_rewards) + (SELECT COALESCE(SUM(score), 0) FROM pass_results)",
        null,
    ).use {
        it.moveToFirst(); it.getLong(0)
    }

    /** A point and the completed-word bookmark survive together, including repeated writes. */
    fun saveProgress(storyId: String, index: Int, reward: RecallReward?, completedPasses: Int = 0) =
        saveProgress(storyId, StoryProgress(index, completedPasses), reward)

    fun saveProgress(storyId: String, progress: StoryProgress, reward: RecallReward? = null) {
        writableDatabase.transaction {
            writeProgress(this, storyId, progress)
            reward?.let {
                insertWithOnConflict("recall_rewards", null, ContentValues().apply {
                    put("token", it.token); put("story_id", it.storyId)
                    put("phrase_index", it.phraseIndex); put("earned_at", it.earnedAt)
                }, SQLiteDatabase.CONFLICT_IGNORE)
            }
        }
    }

    /** The result row itself credits points. A retry leaves a newer bookmark undisturbed. */
    fun savePassResult(result: PassResult, progress: StoryProgress) =
        writableDatabase.transaction {
            val inserted = insertWithOnConflict("pass_results", null, ContentValues().apply {
                put("token", result.token); put("story_id", result.storyId)
                put("score", result.score); put("cpm", result.cpm)
            }, SQLiteDatabase.CONFLICT_IGNORE)
            if (inserted != -1L) {
                writeProgress(this, result.storyId, progress)
            } else {
                check(DatabaseUtils.longForQuery(
                    this, "SELECT COUNT(*) FROM pass_results WHERE token = ?", arrayOf(result.token),
                ) == 1L) { "Could not save the pass result" }
            }
        }

    fun passResults(): List<PassResult> = buildList {
        readableDatabase.rawQuery("SELECT token, story_id, score, cpm FROM pass_results ORDER BY rowid", null)
            .use { cursor ->
                while (cursor.moveToNext()) {
                    add(PassResult(cursor.getString(0), cursor.getString(1), cursor.getInt(2), cursor.getInt(3)))
                }
            }
    }

    fun passBestScores(): Map<String, Int> = buildMap {
        readableDatabase.rawQuery("SELECT story_id, MAX(score) FROM pass_results GROUP BY story_id", null)
            .use { cursor -> while (cursor.moveToNext()) put(cursor.getString(0), cursor.getInt(1)) }
    }

    fun bookmarks(): Map<String, Int> = buildMap {
        readableDatabase.query("bookmarks", null, null, null, null, null, null).use { cursor ->
            while (cursor.moveToNext()) put(cursor.getString(0), cursor.getInt(1))
        }
    }

    fun saveBookmark(storyId: String, index: Int, completedPasses: Int = if (index >= StoryLibrary.find(storyId).phrases.size) 1 else 0) =
        saveProgress(storyId, StoryProgress(index, completedPasses))

    private fun writeProgress(db: SQLiteDatabase, storyId: String, progress: StoryProgress) {
        val bookmark = db.insertWithOnConflict("bookmarks", null, ContentValues().apply {
            put("story_id", storyId); put("phrase_index", progress.index); put("completed_passes", progress.completedPasses)
        }, SQLiteDatabase.CONFLICT_REPLACE)
        check(bookmark != -1L) { "Could not save the bookmark" }
        val pass = progress.pass
        if (pass == null) {
            db.delete("pass_checkpoints", "story_id = ?", arrayOf(storyId))
        } else {
            val checkpoint = db.insertWithOnConflict("pass_checkpoints", null, ContentValues().apply {
                put("story_id", storyId); put("token", pass.token); put("score", pass.score)
                put("confirmed_kana", pass.confirmedKana); put("active_millis", pass.activeMillis)
                put("hint_elapsed", pass.hintElapsed); put("assisted_indices", pass.assistedIndices.joinToString(","))
            }, SQLiteDatabase.CONFLICT_REPLACE)
            check(checkpoint != -1L) { "Could not save the pass checkpoint" }
        }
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
