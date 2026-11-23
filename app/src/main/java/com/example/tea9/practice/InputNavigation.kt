package com.example.tea9.practice

/** Pure input decisions, separate from Android's candidate selection UI. */
object InputNavigation {
    /** Selection, composition-span updates, and deletion alone do not start a test. */
    fun hasInsertedText(previous: String, current: String): Boolean {
        var prefix = 0
        while (prefix < minOf(previous.length, current.length) && previous[prefix] == current[prefix]) prefix++
        var suffix = 0
        while (suffix < minOf(previous.length, current.length) - prefix &&
            previous[previous.lastIndex - suffix] == current[current.lastIndex - suffix]) suffix++
        return current.length > prefix + suffix
    }

    enum class Result { EDITING, ACCEPTED, INCORRECT }

    fun edited(text: String, wasComposing: Boolean, isComposing: Boolean, phrase: StoryPhrase, language: StudyLanguage = StudyLanguage.JAPANESE): Result =
        when {
            isComposing || text.isBlank() -> Result.EDITING
            TypingRules.matches(text, phrase, language) -> Result.ACCEPTED
            wasComposing -> Result.INCORRECT
            else -> Result.EDITING // Direct-entry keyboards may commit one character at a time.
        }

}
