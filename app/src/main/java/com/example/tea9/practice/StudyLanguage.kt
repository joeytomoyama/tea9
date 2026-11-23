package com.example.tea9.practice

/** The script, reading aid and speed unit belong to the selected learning language. */
enum class StudyLanguage(val label: String, val keyboardLocale: String, val inputLabel: String) {
    JAPANESE("Japanese", "ja-JP", "Your Japanese text or hiragana"),
    MANDARIN("Mandarin", "zh-CN", "Your Chinese text"),
    ;

    fun score(phrase: StoryPhrase): Int = when (this) {
        JAPANESE -> phrase.reading.count { it.isLetter() }
        MANDARIN -> phrase.text.count { Character.UnicodeScript.of(it.code) == Character.UnicodeScript.HAN }
    }

    companion object {
        // Existing IDs remain Japanese; Mandarin IDs have a permanent namespace.
        fun forStoryId(id: String) = if (id.startsWith("zh-")) MANDARIN else JAPANESE
    }
}
