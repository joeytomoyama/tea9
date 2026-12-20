package com.example.tea9.practice

/** The terminal index marks a finished pass; that pass is already in the total. */
data class StoryProgress(
    val index: Int = 0,
    val completedPasses: Int = 0,
    val pass: PassCheckpoint? = null,
) {
    fun cumulative(story: Story): Float = completedPasses +
        if (index >= story.phrases.size) 0f else fraction(story)

    fun fraction(story: Story): Float =
        story.phrases.take(index.coerceIn(0, story.phrases.size)).sumOf { it.text.length }.toFloat() / story.text.length
}
