package com.example.tea9.practice

import java.util.UUID
import kotlin.math.roundToInt

data class PassCheckpoint(
    val token: String,
    val score: Int?, // An older bookmark midway through a pass has no complete score.
    val confirmedKana: Int = 0,
    val activeMillis: Long = 0,
    val hintElapsed: Long = 0,
    val assistedIndices: Set<Int> = emptySet(),
)

data class PassResult(val token: String, val storyId: String, val score: Int, val cpm: Int)

internal class JapanesePass(saved: PassCheckpoint?, index: Int, now: Long, available: Boolean) {
    private val token = saved?.token ?: UUID.randomUUID().toString()
    private var score = if (saved != null) saved.score else 0.takeIf { index == 0 }
    private var confirmedKana = saved?.confirmedKana ?: 0
    private var hintElapsed = saved?.hintElapsed ?: 0
    private var hintStartedAt = now.takeIf { available }
    private var activeMillis = saved?.activeMillis ?: 0
    private var activeStartedAt = now.takeIf { available }
    private var idleAt = now + IDLE_LIMIT_MS
    private val assistedIndices = saved?.assistedIndices.orEmpty().toMutableSet()

    fun hintElapsed(now: Long): Long = hintElapsed + (hintStartedAt?.let { now - it } ?: 0)

    fun setAvailability(now: Long, hintsAvailable: Boolean, typingAvailable: Boolean) {
        if (hintsAvailable != (hintStartedAt != null)) {
            hintElapsed = hintElapsed(now)
            hintStartedAt = now.takeIf { hintsAvailable }
        }
        if (typingAvailable != (activeStartedAt != null)) {
            activeMillis = activeMillis(now)
            activeStartedAt = now.takeIf { typingAvailable }
            idleAt = now + IDLE_LIMIT_MS
        }
    }

    private fun activeMillis(now: Long): Long =
        activeMillis + (activeStartedAt?.let { minOf(now, idleAt) - it } ?: 0)

    fun edit(now: Long) {
        if (activeStartedAt == null) return
        activeMillis = activeMillis(now)
        activeStartedAt = now
        idleAt = now + IDLE_LIMIT_MS
    }

    fun useLookup(index: Int) { assistedIndices.add(index) }

    fun accept(index: Int, phrase: StoryPhrase, now: Long): RecallTier? {
        val assisted = assistedIndices.remove(index)
        val bonus = score?.let {
            RecallRules.japaneseBonusTier(hintElapsed(now), phrase, assisted).also { tier ->
                score = it + (tier?.japaneseChunkBonus ?: 0)
                confirmedKana += RecallRules.kanaCount(phrase)
            }
        }
        hintElapsed = 0
        if (hintStartedAt != null) hintStartedAt = now
        return bonus
    }

    fun checkpoint(now: Long, phrase: StoryPhrase): PassCheckpoint = PassCheckpoint(
        token, score, confirmedKana, activeMillis(now),
        hintElapsed(now).coerceAtMost(RecallRules.readingDelay(phrase)),
        assistedIndices.toSet(),
    )

    fun result(storyId: String, now: Long): PassResult? = score?.let {
        val duration = activeMillis(now)
        val cpm = if (duration > 0) (confirmedKana * 60_000.0 / duration).roundToInt() else 0
        PassResult(token, storyId, it, cpm)
    }

    private companion object {
        const val IDLE_LIMIT_MS = 5_000L
    }
}
