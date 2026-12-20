package com.example.tea9.practice

import android.content.res.AssetManager
import androidx.annotation.WorkerThread

data class KanjiEntry(
    val character: String,
    val meanings: List<String>,
    val onReadings: List<String>,
    val kunReadings: List<String>,
    val radical: String,
    val strokeCount: Int,
)

class CharacterLookup private constructor(private val entries: Map<String, KanjiEntry>) {
    fun find(character: String): KanjiEntry? = entries[character]

    companion object {
        @Volatile private var cached: CharacterLookup? = null

        @WorkerThread
        fun load(assets: AssetManager): CharacterLookup = cached ?: synchronized(this) {
            cached ?: readDictionary(assets).also { cached = it }
        }

        fun isKanji(codePoint: Int): Boolean =
            Character.isIdeographic(codePoint) && Character.isLetter(codePoint) &&
                Character.UnicodeScript.of(codePoint) == Character.UnicodeScript.HAN

        private fun readDictionary(assets: AssetManager): CharacterLookup {
            val entries = assets.open("kanjidic2/entries.tsv").bufferedReader().useLines { lines ->
                lines.filterNot { it.startsWith('#') }.map { line ->
                    val fields = line.split('\t', limit = 6)
                    val (character, meanings, onReadings, kunReadings, radical) = fields
                    KanjiEntry(
                        character = character,
                        meanings = values(meanings),
                        onReadings = values(onReadings),
                        kunReadings = values(kunReadings),
                        radical = radical,
                        strokeCount = fields[5].toInt(),
                    )
                }.associateBy(KanjiEntry::character)
            }
            return CharacterLookup(entries)
        }

        private fun values(field: String): List<String> =
            if (field.isEmpty()) emptyList() else field.split('|')
    }
}
