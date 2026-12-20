package com.example.tea9.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import com.example.tea9.ui.icons.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.intl.LocaleList
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tea9.PracticeUi
import com.example.tea9.Tea9ViewModel
import com.example.tea9.practice.*
import java.text.SimpleDateFormat
import java.util.Date
import kotlinx.coroutines.launch
import kotlin.math.ceil
import kotlin.math.roundToInt

@Composable
fun Tea9App(model: Tea9ViewModel) {
    val motion = rememberRecallFeedback(model)
    Scaffold(Modifier.fillMaxSize().imePadding()) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when {
                !model.ready -> Column(Modifier.padding(20.dp)) {
                    Brand()
                    if (model.storageError == null) CircularProgressIndicator()
                    else Text(model.storageError!!)
                }
                model.route == "profile" -> Profile(model)
                model.route == "result" -> model.viewedResult?.let { ResultScreen(model, it) }
                model.route == "practice" -> model.session?.let { TypingScreen(model, it, motion) }
                else -> Stories(model)
            }
            TestCompletionToasts(model, Modifier.align(Alignment.TopCenter).padding(top = 84.dp))
            model.storageError?.let { message ->
                Surface(Modifier.align(Alignment.BottomCenter).padding(12.dp), color = MaterialTheme.colorScheme.errorContainer) {
                    Text(message, Modifier.padding(12.dp))
                }
            }
        }
    }
}

@Composable
private fun Brand(modifier: Modifier = Modifier) {
    Text("tea9", modifier, fontSize = 32.sp, lineHeight = 40.sp, fontWeight = FontWeight.Bold)
}

@Composable
private fun Header(
    timed: Boolean,
    onTimer: () -> Unit,
    onProfile: (() -> Unit)? = null,
    points: Long = 0,
    motion: RecallMotion? = null,
    timerEnabled: Boolean = true,
) {
    Row(Modifier.fillMaxWidth().height(48.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        if (onProfile != null) IconButton(onClick = onProfile) {
            Icon(Icons.Filled.AccountCircle, contentDescription = "Profile", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
        }
        Brand(Modifier.weight(1f))
        RecallPoints(points, motion)
        OutlinedIconToggleButton(
            checked = timed, onCheckedChange = { onTimer() }, enabled = timerEnabled, modifier = Modifier.testTag("stopwatch"),
            shape = CircleShape,
            colors = IconButtonDefaults.outlinedIconToggleButtonColors(
                checkedContainerColor = MaterialTheme.colorScheme.inverseSurface,
                checkedContentColor = MaterialTheme.colorScheme.inverseOnSurface,
            ),
        ) {
            Icon(Icons.Outlined.Timer, contentDescription = if (timed) "Turn off one-minute test" else "Turn on one-minute test")
        }
    }
}

@Composable
private fun LanguagePicker(model: Tea9ViewModel) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        StudyLanguage.entries.forEach { language ->
            FilterChip(selected = model.language == language, onClick = { model.selectLanguage(language) },
                label = { Text(language.label) }, modifier = Modifier.testTag("language-${language.name}"))
        }
    }
}

@Composable
private fun Stories(model: Tea9ViewModel) {
    val language = model.language
    val levels = remember(language) { Difficulty.forLanguage(language) }
    val selected = model.selectedDifficulty
    val scope = rememberCoroutineScope()
    val groups = remember(language) { levels.associateWith { level -> StoryLibrary.forLanguage(language).filter { it.difficulty == level } } }
    // Every group contributes one heading followed by its story cards.
    val headingIndexes = remember(language) { levels.associateWith { level ->
        levels.takeWhile { it != level }.sumOf { groups.getValue(it).size + 1 }
    } }
    val listState = key(language) { rememberLazyListState(headingIndexes.getValue(selected)) }
    LaunchedEffect(language) { listState.scrollToItem(headingIndexes.getValue(selected)) }

    fun jumpTo(level: Difficulty) {
        model.selectDifficulty(level)
        scope.launch { listState.animateScrollToItem(headingIndexes.getValue(level)) }
    }

    Column(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Header(model.timerSelected, model::toggleTimer, model::profile, model.points)
            LanguagePicker(model)
            Text("Stories", style = MaterialTheme.typography.headlineSmall)
            if (language == StudyLanguage.MANDARIN) {
                Text("HSK 3.0 · suggested reading levels", style = MaterialTheme.typography.bodySmall)
                val shortcutState = rememberLazyListState(levels.indexOf(selected))
                LaunchedEffect(language) { shortcutState.scrollToItem(levels.indexOf(selected)) }
                LazyRow(
                    Modifier.fillMaxWidth().testTag("hskLevels"),
                    state = shortcutState,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    items(levels, key = { it.name }) { level ->
                        DifficultyShortcut(level, selected == level, onClick = { jumpTo(level) })
                    }
                }
            } else Row(Modifier.fillMaxWidth()) {
                levels.forEach { level ->
                    DifficultyShortcut(
                        level, selected == level, onClick = { jumpTo(level) },
                        modifier = Modifier.weight(if (level == Difficulty.N6) 2f else 1f),
                        padding = PaddingValues(0.dp),
                    )
                }
            }
        }
        LazyColumn(Modifier.weight(1f).fillMaxWidth().testTag("stories"), state = listState,
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            levels.forEach { level ->
                item(key = "heading-${level.name}") {
                    Text(level.heading, Modifier.padding(top = if (level == levels.first()) 0.dp else 16.dp)
                        .testTag("heading-${level.name}"), style = MaterialTheme.typography.titleMedium)
                }
                items(groups.getValue(level), key = { it.id }) { story ->
                    val progress = model.progressFor(story).cumulative(story)
                    val percentage = (progress * 100).roundToInt()
                    Card(onClick = { model.openStory(story) }, modifier = Modifier.fillMaxWidth().testTag("story-${story.id}"),
                        shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHighest)) {
                        Column(Modifier.padding(16.dp).heightIn(min = 72.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(story.title, fontSize = 18.sp, lineHeight = 26.sp)
                            Column {
                                Text(story.description, style = MaterialTheme.typography.bodyMedium)
                                Text("${story.text.length} characters" + if (progress > 0) " · $percentage%" else "", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DifficultyShortcut(
    level: Difficulty,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    padding: PaddingValues = ButtonDefaults.TextButtonContentPadding,
) {
    TextButton(
        onClick = onClick,
        modifier = modifier.testTag("jump-${level.name}").semantics { selected = isSelected },
        contentPadding = padding,
        colors = if (isSelected) ButtonDefaults.textButtonColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ) else ButtonDefaults.textButtonColors(),
    ) {
        Text(level.label, maxLines = 1)
    }
}

@Composable
private fun TypingScreen(model: Tea9ViewModel, state: PracticeUi, motion: RecallMotion) {
    var confirmRestart by rememberSaveable(state.story.id) { mutableStateOf(false) }
    var lookupAnchor by rememberSaveable(state.story.id) { mutableFloatStateOf(0.5f) }
    val lookupArea = remember { LookupHitArea() }
    val dismissLookup = remember(model) { model::dismissLookup }
    val japanese = state.story.language == StudyLanguage.JAPANESE
    val focus = LocalFocusManager.current
    if (confirmRestart) {
        DisposableEffect(model) {
            model.setPracticeDialogOpen(true)
            onDispose { model.setPracticeDialogOpen(false) }
        }
    }
    val outsideLookup = if (state.lookupCharacter != null) {
        lookupArea.dismissOnOutsideGesture(dismissLookup)
    } else Modifier
    Column(Modifier.fillMaxSize().then(outsideLookup)) {
        Box(Modifier.padding(start = 20.dp, end = 20.dp, top = 20.dp)) {
            Header(state.remaining != null, model::toggleTimer, points = model.points,
                motion = motion.takeUnless { japanese }, timerEnabled = !japanese || !state.finished)
        }
        Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(state.story.title, style = MaterialTheme.typography.headlineSmall)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("${(state.progress * 100).roundToInt()}%", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.testTag("storyPercentage"))
                state.remaining?.let { remaining ->
                    Text(TypingRules.formatTime(ceil(remaining / 1_000.0).toLong() * 1_000),
                        style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, modifier = Modifier.testTag("countdown"))
                }
            }
            LinearProgressIndicator(progress = { state.passProgress }, modifier = Modifier.fillMaxWidth())
            if (!state.finished) {
                Column {
                    val showingRequiredChunk = state.index == state.browseIndex
                    WordCarousel(
                        state.story, state.browseIndex,
                        translationVisible = showingRequiredChunk && state.translationVisible,
                        readingVisible = showingRequiredChunk && state.readingVisible,
                        modifier = Modifier.recallResponse(motion),
                        onBrowse = if (japanese) model::browse else null,
                        onKanji = if (japanese) { index, character, anchor ->
                            lookupAnchor = anchor
                            model.openLookup(index, character)
                        } else null,
                    )
                    state.lookupCharacter?.let { character ->
                        CharacterLookupCard(character, lookupAnchor, lookupArea.trackBounds())
                    }
                }
                OutlinedTextField(
                    value = model.input, onValueChange = model::edit,
                    modifier = Modifier.fillMaxWidth().testTag("typingInput"),
                    label = { Text(state.story.language.inputLabel) }, singleLine = true,
                    isError = model.error,
                    supportingText = if (model.error) ({ Text("That doesn’t match yet. Check the phrase or wait for a hint.") }) else null,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.None,
                        autoCorrectEnabled = false, imeAction = ImeAction.Next,
                        // Request the learning language; the system keyboard retains the final choice.
                        hintLocales = LocaleList(state.story.language.keyboardLocale)),
                    keyboardActions = KeyboardActions(onNext = { model.submit() }),
                )
            } else if (japanese) {
                StoryPassResult(state, model::replayPass, model::nextStory)
            } else {
                Text("Story complete", style = MaterialTheme.typography.headlineSmall)
            }
            state.notice?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
            if (!japanese) Text(state.story.text, fontSize = 18.sp, lineHeight = 32.sp)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TextButton(onClick = { focus.clearFocus(); model.back() }, Modifier.weight(1f)) { Text("Back") }
                OutlinedButton(onClick = { confirmRestart = true }, Modifier.weight(1f)) { Text("Restart") }
            }
        }
    }
    if (confirmRestart) AlertDialog(
        onDismissRequest = { confirmRestart = false }, title = { Text("Restart this story?") },
        text = { Text("Your progress in this story will return to 0%.") },
        confirmButton = { TextButton(onClick = { model.restart(); confirmRestart = false }) { Text("Restart") } },
        dismissButton = { TextButton(onClick = { confirmRestart = false }) { Text("Keep progress") } },
    )
}

@Composable
private fun StoryPassResult(state: PracticeUi, onReplay: () -> Unit, onNext: () -> Unit) {
    Card(Modifier.fillMaxWidth().testTag("storyPassResult")) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Story complete", style = MaterialTheme.typography.titleLarge)
            state.passResult?.let { result ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PassMetric("Pass score", result.score, Modifier.weight(1f).testTag("passScore"))
                    PassMetric("Personal best", result.personalBest, Modifier.weight(1f).testTag("passBest"))
                    PassMetric("Pass CPM", result.cpm, Modifier.weight(1f).testTag("passCpm"))
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onReplay, Modifier.weight(1f)) { Text("Replay") }
                if (state.hasNextStory) Button(onClick = onNext, Modifier.weight(1f)) { Text("Next story") }
            }
        }
    }
}

@Composable
private fun PassMetric(label: String, value: Int, modifier: Modifier) {
    Column(modifier.semantics(mergeDescendants = true) {}) {
        Text(value.toString(), style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun Stat(value: String, label: String, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHighest)) {
        Column(Modifier.padding(16.dp).heightIn(min = 80.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(value, fontSize = 28.sp, fontWeight = FontWeight.Medium)
            Text(label, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun ResultScreen(model: Tea9ViewModel, result: TestResult) {
    val focus = LocalFocusManager.current
    LaunchedEffect(result.token) { focus.clearFocus() }
    val language = result.language
    val results = model.historyFor(language, result.difficulty)
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Brand()
        Text("Test complete", style = MaterialTheme.typography.headlineSmall)
        Text("${language.label} · ${result.difficulty.label}")
        Text("60 seconds", style = MaterialTheme.typography.bodyMedium)
        Text("${result.cpm}", fontSize = 64.sp, color = MaterialTheme.colorScheme.primary, modifier = Modifier.testTag("testResultCpm"))
        Text(if (language == StudyLanguage.MANDARIN) "Chinese characters per minute" else "kana characters per minute", style = MaterialTheme.typography.bodyMedium)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Stat("${results.maxOfOrNull { it.cpm } ?: result.cpm}", "Personal best", Modifier.weight(1f))
            Stat("${results.size}", "Tests completed", Modifier.weight(1f))
            Stat("${result.mistakes}", "Incorrect confirmations", Modifier.weight(1f))
        }
        Text("Started with · ${StoryLibrary.find(result.storyId).title}")
        Button(onClick = model::retryTest, modifier = Modifier.fillMaxWidth()) { Text("Test again") }
        OutlinedButton(onClick = model::profile, modifier = Modifier.fillMaxWidth()) { Text("View progress") }
        TextButton(onClick = model::dismissResult, modifier = Modifier.fillMaxWidth()) { Text("Continue typing") }
        TextButton(onClick = model::back, modifier = Modifier.fillMaxWidth()) { Text("Back") }
    }
}

@Composable
private fun Profile(model: Tea9ViewModel) {
    val locale = LocalConfiguration.current.locales[0]
    val results = model.historyFor()
    LazyColumn(Modifier.fillMaxSize().testTag("profile"), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { Brand() }
        item { Text("Profile", style = MaterialTheme.typography.headlineSmall) }
        item { Stat("${model.points}", "Recall points") }
        item { LanguagePicker(model) }
        item { Text("${model.language.label} · one-minute tests", style = MaterialTheme.typography.bodyMedium) }
        item { TextButton(onClick = model::back, Modifier.fillMaxWidth()) { Text("Back") } }
        if (results.isEmpty()) {
            item {
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHighest)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Your first test starts here.", style = MaterialTheme.typography.titleMedium)
                        Text("Complete a one-minute test to record your typing speed.")
                    }
                }
            }
            item {
                Button(onClick = model::chooseTestStory, modifier = Modifier.fillMaxWidth()) {
                    Text("Start your first test")
                }
            }
        } else {
            Difficulty.forLanguage(model.language).forEach { difficulty ->
                val group = model.historyFor(model.language, difficulty)
                if (group.isNotEmpty()) {
                    item(key = "difficulty-${difficulty.name}") { Text(difficulty.label, style = MaterialTheme.typography.titleLarge) }
                    historyGroup(group, locale)
                }
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.historyGroup(results: List<TestResult>, locale: java.util.Locale) {
    item {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Stat("${results.last().cpm}", "Latest CPM", Modifier.weight(1f))
            Stat("${results.maxOf { it.cpm }}", "Best CPM", Modifier.weight(1f))
            Stat("${results.size}", "Tests completed", Modifier.weight(1f))
        }
    }
    item { HistoryChart(results) }
    item { Text("Recent tests", style = MaterialTheme.typography.titleMedium) }
    items(results.asReversed(), key = { it.token }) { result ->
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(SimpleDateFormat("d MMM · HH:mm", locale).format(Date(result.completedAt)), style = MaterialTheme.typography.titleMedium)
            Text("${result.cpm} CPM · ${StoryLibrary.find(result.storyId).title}", style = MaterialTheme.typography.bodyMedium)
            HorizontalDivider()
        }
    }
}
