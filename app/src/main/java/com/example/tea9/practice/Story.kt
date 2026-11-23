package com.example.tea9.practice

import java.text.Normalizer

data class StoryPhrase(val text: String, val reading: String, val meaning: String)

enum class Difficulty(val label: String, val heading: String) {
    // Keep the internal key stable; this is an introduction, not a JLPT level.
    N6("Very basic", "Very basic"),
    N5("N5", "Around N5"),
    N4("N4", "Around N4"),
    N3("N3", "Around N3"),
    N2("N2", "Around N2"),
    N1("N1", "Around N1"),
    ZH_BASIC("Very basic", "Very basic"),
    HSK1("HSK 1", "Around HSK 1"),
    HSK2("HSK 2", "Around HSK 2"),
    HSK3("HSK 3", "Around HSK 3"),
    HSK4("HSK 4", "Around HSK 4"),
    HSK5("HSK 5", "Around HSK 5"),
    HSK6("HSK 6", "Around HSK 6"),
    HSK7("HSK 7", "Around HSK 7"),
    HSK8("HSK 8", "Around HSK 8"),
    HSK9("HSK 9", "Around HSK 9"),
    ;
    val language: StudyLanguage get() = if (this == ZH_BASIC || name.startsWith("HSK")) StudyLanguage.MANDARIN else StudyLanguage.JAPANESE
    companion object {
        fun forLanguage(language: StudyLanguage) = entries.filter { it.language == language }
    }
}

data class Story(val id: String, val title: String, val description: String, val phrases: List<StoryPhrase>,
    val difficulty: Difficulty = Difficulty.N2) {
    val language: StudyLanguage get() = difficulty.language
    val text: String get() = phrases.joinToString("") { it.text }
}

// TODO: Load ordered stories, difficulty metadata, readings and translations from the
// NativeFingers backend through a repository. Keep phrase order supplied by the story.
object StoryLibrary {
    val stories: List<Story> by lazy {
        // Editorial estimates, ordered from our custom starter tier to advanced reading.
        val originals = listOf(firstStory) + additionalStories
        Difficulty.forLanguage(StudyLanguage.JAPANESE).flatMap { level ->
            leveledStories.filter { it.difficulty == level } + originals.filter { it.difficulty == level }
        }
    }

    val chinese: List<Story> get() = mandarinStories
    fun forLanguage(language: StudyLanguage): List<Story> = when (language) {
        StudyLanguage.JAPANESE -> stories
        StudyLanguage.MANDARIN -> chinese
    }
    fun find(id: String): Story = (stories + chinese).firstOrNull { it.id == id } ?: firstStory
    val firstStory = Story(
        id = "a-small-step",
        title = "小さな一歩",
        description = "A small step",
        phrases = listOf(
            StoryPhrase("将来の", "しょうらいの", "for the future"),
            StoryPhrase("目標を", "もくひょうを", "a goal"),
            StoryPhrase("見失った", "みうしなった", "lost sight of it"),
            StoryPhrase("とき、", "とき、", "when"),
            StoryPhrase("私は", "わたしは", "I"),
            StoryPhrase("静かな", "しずかな", "quiet"),
            StoryPhrase("喫茶店に", "きっさてんに", "to a café"),
            StoryPhrase("立ち寄った。", "たちよった。", "stopped by."),
            StoryPhrase("窓の", "まどの", "the window’s"),
            StoryPhrase("外では、", "そとでは、", "outside,"),
            StoryPhrase("雨が", "あめが", "the rain"),
            StoryPhrase("次第に", "しだいに", "gradually"),
            StoryPhrase("弱まっていた。", "よわまっていた。", "was easing."),
            StoryPhrase("温かい", "あたたかい", "warm"),
            StoryPhrase("お茶を", "おちゃを", "tea"),
            StoryPhrase("飲みながら、", "のみながら、", "while drinking,"),
            StoryPhrase("失敗は", "しっぱいは", "failure"),
            StoryPhrase("必ずしも", "かならずしも", "not necessarily"),
            StoryPhrase("無駄ではないと", "むだではないと", "is not wasted effort, I"),
            StoryPhrase("気づいた。", "きづいた。", "realized."),
            StoryPhrase("大切なのは、", "たいせつなのは、", "what matters is"),
            StoryPhrase("完璧な", "かんぺきな", "a perfect"),
            StoryPhrase("計画よりも、", "けいかくよりも、", "rather than a plan,"),
            StoryPhrase("試行錯誤を", "しこうさくごを", "trial and error"),
            StoryPhrase("重ねる", "かさねる", "repeated"),
            StoryPhrase("ことだ。", "ことだ。", "is the important thing."),
            StoryPhrase("私は", "わたしは", "I"),
            StoryPhrase("手帳に", "てちょうに", "in my notebook"),
            StoryPhrase("明日の", "あしたの", "tomorrow’s"),
            StoryPhrase("小さな", "ちいさな", "small"),
            StoryPhrase("一歩を", "いっぽを", "step"),
            StoryPhrase("書き留めた。", "かきとめた。", "wrote down.")
        )
    )
}

object TypingRules {
    const val MEANING_DELAY_MS = 3_000L
    const val READING_DELAY_MS = 8_000L

    fun matches(input: String, phrase: StoryPhrase, language: StudyLanguage = StudyLanguage.JAPANESE): Boolean {
        val normalized = normalize(input)
        // Punctuation is shown in the story but optional when submitting a phrase.
        return normalized.isNotEmpty() &&
            (normalized == normalize(phrase.text) ||
                (language == StudyLanguage.JAPANESE && normalized == normalize(phrase.reading)))
    }

    private fun normalize(value: String): String =
        Normalizer.normalize(value, Normalizer.Form.NFKC)
            .trim()
            .filterNot { it in "「」『』“”‘’" }
            .trimEnd('。', '、', '.', ',', '，', '！', '？', '；', '：', '!', '?', ';', ':')

    fun formatTime(milliseconds: Long): String {
        val seconds = milliseconds / 1_000
        return "%02d:%02d".format(seconds / 60, seconds % 60)
    }
}
