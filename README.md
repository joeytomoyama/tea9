# tea9

Native Android Japanese and Mandarin typing practice, built with Kotlin, Jetpack Compose and Material 3.
Open this directory in Android Studio and run `app`.

## Practice

Choose **Japanese** or **Mandarin** in the main menu; tea9 remembers the choice.
There are 81 Japanese texts grouped from **Very basic** through **N5–N1**, plus
30 Simplified Chinese texts: three **Very basic** introductions, followed by three
each at suggested **HSK 3.0 levels 1–9**.
Levels are editorial reading estimates. The Japanese shortcuts stay in one row;
the nine HSK shortcuts scroll horizontally. The header remains visible while the
story list scrolls. Each language remembers the last difficulty shortcut you selected and
opens Stories at that section. Very basic is a mostly kana introduction to Japanese typing.
Tap a story card to resume
at its saved word. The profile icon opens your local test history. The stopwatch is
off by default, and stays available at the top right during typing.

- The current word stays centered, with the previous word on the left and the next
  on the right. Previous words use leading ellipses; next words use trailing ellipses.
  The first previous slot and last next slot stay empty. Navigation animates for 280 ms.
- In Japanese, swipe the carousel to review earlier chunks or look ahead. Your draft,
  required answer and bookmark stay in place until you confirm the answer. Tap a
  kanji for its offline meanings, on and kun readings, radical and stroke count.
  Swipe or tap outside the card to dismiss it. The bundled dictionary is derived
  from [KANJIDIC2](app/src/main/assets/kanjidic2/NOTICE.txt).
- Both hints use the full card width. For a three-kana Japanese reading, meaning
  appears at 3 seconds and hiragana appears at 8 seconds. Shorter and longer
  readings scale both deadlines proportionally. Mandarin retains fixed 3- and
  8-second deadlines.
- Practice chunks separate clear word boundaries while keeping particles,
  verb inflections and lexical compounds together. The chunk review preserves
  each full story and reading; existing bookmarks migrate to the same text position.
- Use any compatible keyboard, including T9. IME composition and candidate selection
  do not advance the word. Committing a matching Japanese form or reading advances
  automatically; final punctuation is optional. In Mandarin, commit the matching
  Simplified Chinese characters; pinyin is the reading hint rather than accepted input.
- Backspace only edits the current draft. Correctly completed words stay locked;
  deleting on an empty draft leaves your position and saved progress unchanged.
- Cumulative story progress is shown as a percentage: each completed pass adds 100%.
  The progress bar shows the current pass. **Back** and **Restart**
  sit side by side. Restart asks for confirmation and only resets that story.
- After a Japanese story pass, the inline result shows the pass score, story
  personal best and pass CPM. Choose Replay or Next story to continue. Mandarin
  free practice and one-minute tests still advance automatically. Bookmarks and
  cumulative progress are saved per story.

## Japanese pass scores and recall points

A correct Japanese confirmation earns two points before the meaning deadline
and one before the hiragana deadline. Looking up a kanji counts as meaning help
for that chunk, including during lookahead. Reviewing a completed chunk leaves
its earned bonus intact.

Pass CPM counts canonical kana and divides by active typing time. Text edits,
including IME composition, resume the clock. Idle gaps count up to five seconds,
and the clock pauses in lookup and while practice is away. Japanese hint
deadlines continue during lookup and carousel review. Partial passes preserve
scoring, active time and hint progress across visits. A bookmark saved before
pass scoring can be finished in practice. Scoring begins with the next full pass.

SQLite credits completed Japanese pass scores to lifetime recall points once.
Restart clears the story's cumulative progress and current pass while preserving
completed results, personal bests and lifetime points. Mandarin continues to
earn one lifetime point per correct early chunk.

Early confirmations play one of two CC0 Kenney sounds and use adaptive haptic
and card-motion feedback. Audio uses normal media volume. Haptics honor system
preferences. See `design/audio` for the sound source, license and preview.

## One-minute tests

Switch the stopwatch on at any point, including while composing a word. The current
word and draft stay in place, and the timer appears at **01:00** opposite the
percentage. It stays armed until you insert or replace text, including IME
composition. Focusing the field, moving the cursor, or deleting text does not start
it. Once started, the countdown keeps running even if you clear the draft. Switching
off continues Free typing immediately and discards the unfinished attempt. Back and Restart also discard an unfinished attempt.

The timer uses monotonic elapsed time and includes time in the background and
activity recreation. Each attempt keeps the language and difficulty selected when it was armed.
Finishing a story advances within that group with the same deadline and accumulated
score. Timed practice replays stories in the group when necessary, even if the group
contains only one story.
A killed application cannot resume an active test; completed history and bookmarks
remain saved.

Only completed 60-second attempts are recorded. Japanese CPM counts the confirmed hiragana reading's letters; Mandarin counts
confirmed Hanzi. Punctuation is excluded. Completed words are locked and counted
once; words completed before the starting point are not credited. A word already
partly typed when new input starts the countdown is excluded from that attempt's
score. At 60 seconds the score is saved exactly once and the user keeps typing in
Free mode, retaining the draft, composition, keyboard focus and story position.

Android's official Material 3 SnackbarHost library shows a tappable toast-style
message below the header for six seconds (extended by accessibility settings).
The host renders inline without a separate window, preserving real keyboard taps. It
shows the CPM and “New personal best” only for the first test or a score strictly
above the previous best; ties say “Test complete”. The whole toast opens the existing
result screen. Continue typing / system Back returns to the retained draft; Test
again arms a new minute at the current position. Viewing results explicitly cancels
any newer unfinished attempt. The score remains available in Profile after the
toast disappears. A third-party Sonner popup was evaluated and removed after real
touch tests; Material 3 is already a project dependency and adds no new runtime.

The result screen shows the saved language and difficulty, CPM, personal best, test
count and incorrect confirmations. Bests and counts use only that language and difficulty.
Its story label identifies where the attempt started, even if it spanned stories.
Profile plots real saved results with GraphView and lists their dates in separate
difficulty groups for the selected language. No fabricated
history is included.

## Local data and future backend

`data/Tea9Database.kt` uses SQLite for bookmarks, Japanese pass scores and completed
tests. Writes are serialized off the UI thread. Unique pass and attempt tokens
prevent duplicate results.
`practice/AdditionalStories.kt` contains ten original texts with ordered phrase
readings and English hints, in addition to the original 小さな一歩.
`practice/LeveledStories.kt` adds 30 more original texts, five per difficulty,
with 1,393 annotated chunks. The original 11 stories retain their IDs and bookmarks. Vocabulary level
is provisional, not a certified JLPT classification.

This version has no custom keyboard, accounts, or network requests.
TODOs mark story loading and test-result synchronization for a future NativeFingers
repository. Reference assets in `design/reference` come from the approved Figma file;
the sample chart is reference only. The app draws actual history using
[GraphView](https://github.com/jjoe64/GraphView), and uses the matching Material
AccountCircle and outlined Timer icons.

The launcher and system splash screen use the approved **Nine Keys** logo.
Adaptive, monochrome and legacy launcher assets plus light/dark splash vectors
are generated from the original Figma SVGs in `design/branding`. AndroidX
SplashScreen provides the launch treatment across supported Android versions.

## Verification

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:lintDebug :app:assembleDebugAndroidTest
# With a device/emulator:
./gradlew :app:connectedDebugAndroidTest
```

Unit coverage includes input validation, timer boundaries, switching modes, early
story completion, scoring, forward progression and all 111 texts' reading data.
Device coverage includes IME composition/commit, soft and physical Backspace,
mode switching with a draft, carousel boundaries and SQLite persistence.

Verified on 14 November 2026: version 1.11 debug APK build, 38 unit tests, 29 emulator
tests on API 37, and lint with zero errors. Tests cover cross-story timing/scoring,
completion without interruption, retained active composition, real Gboard touch
input during the toast, timed dismissal, tapping results and restoring the draft.
Previous input, reward, carousel, timer and SQLite checks also pass. The emulator's
pre-test database was restored; completed history/bookmarks/points retain schema 3.
Figma's editable one-minute flow was updated and visually checked for 1.7; the 1.8 text expansion is bundled in Android. Physical haptic
quality and release frame timing across manufacturers have not been benchmarked.
Version 1.9 also verifies both hints fit the full card width and ellipsize only at
its edge; the selected grammar panel remains a Figma design.
The current GraphView artifact uses Jetifier; migrate it before AGP 10.

## Mandarin

Mandarin has the same timer, saved bookmarks, restart, forward-only commits,
full-width hints, two recall reward tiers, sound, bounce, haptics and optional test
results toast. Meaning appears at 3 seconds and pinyin at 8 seconds. Android gets
`zh-CN` for the keyboard-language hint (`ja-JP` for Japanese); the system keyboard
retains the final choice. No keyboard is bundled or forced.

Mandarin CPM counts confirmed Hanzi excluding punctuation; Japanese preserves its
existing kana-letter count. Graphs and personal bests are separate by language and difficulty.
Recall points remain a shared total. Schema 5 stores bookmarks, tests, and Japanese pass scores. Story IDs
remain stable. Selection is stored in `tea9_settings` preferences.
No backend or runtime pronunciation service is required.

See [Mandarin catalogue and framework sources](design/stories/mandarin/README.md).
The 7–9 official syllabus is shared; the app offers three editorial difficulty
subgroups. The grammar panel remains Figma-only for both languages.

## Curated Japanese kanji targets · issue #2

[Core kanji v1.0.0](design/kanji/README.md) assigns 2,062 OpenJLPT candidates to
N5–N1, with selected word/reading targets, source evidence and reviewed exclusions.
This editorial inventory is separate from story coverage and app behavior.
Validate it offline with `python3 tools/validate_kanji_targets.py`; run its CLI
checks with `python3 -m unittest discover -s tools/tests -p 'test_validate_kanji_targets.py'`.

## Story passes and test difficulty · issue #1

Schema 4 stores completed passes with each story bookmark and saves language and
difficulty on each completed attempt. Opening a finished story begins its next
pass at the existing total; completing words advances the percentage. Restart
resets only that story’s pass count and position, retaining recall points.

Device coverage includes 100%/150%/200%/300% progress, partial replay after a fresh
app model loads saved data, same-difficulty continuation and wrapping, singleton
Japanese Very basic and Mandarin HSK tests, and separate result/history groups.
The schema 5 upgrade recovers one completed pass from a terminal Japanese bookmark
whose count is zero. Partial bookmarks keep their saved progress.

Verified on 23 November 2026: debug build, all 38 unit tests, all 37 API 37
emulator tests, and lint with zero errors (20 warnings). Standards and spec
reviews completed. Pre-test emulator databases and preferences were restored.
