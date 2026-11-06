# tea9

Native Android Japanese typing practice, built with Kotlin, Jetpack Compose and Material 3.
Open this directory in Android Studio and run `app`.

## Practice

The scrollable menu has 41 Japanese stories grouped from **(N6)** through **N5, N4,
N3, N2, N1**. The header stays visible; level buttons jump to each group. (N6) is
our custom starter tier, and N5–N1 are approximate editorial reading levels.
Tap a story card to resume
at its saved word. The profile icon opens your local test history. The stopwatch is
off by default, and stays available at the top right during typing.

- The current word stays centered, with the previous word on the left and the next
  on the right. Previous words use leading ellipses; next words use trailing ellipses.
  The first previous slot and last next slot stay empty. Navigation animates for 280 ms.
- Meaning appears after 3 seconds, hiragana after 8 seconds on each word.
- Practice chunks separate clear word boundaries while keeping particles,
  verb inflections and lexical compounds together. The chunk review preserves
  each full story and reading; existing bookmarks migrate to the same text position.
- Use any Japanese keyboard, including T9. IME composition and candidate selection
  do not advance the word. Committing a matching Japanese form or reading advances
  automatically; final punctuation is optional.
- Backspace only edits the current draft. Correctly completed words stay locked;
  deleting on an empty draft leaves your position and saved progress unchanged.
- Story progress is shown as a percentage and progress bar. **Back** and **Restart**
  sit side by side. Restart asks for confirmation and only resets that story.
- Free practice continues into the next bundled story when a story is completed.
  Saved bookmarks are independent for each story. After finishing all 41, use
  Restart to repeat a story.

## Early recall points

Confirm a correct chunk before its hiragana starts appearing at 8 seconds to earn
**+1 recall point**, in either mode. Before the translation starts at 3 seconds,
confirmation_002 plays with a stronger deep bump and larger playful bounce.
From 3 seconds until hiragana starts at 8 seconds, confirmation_003 plays with a
softer bump and smaller bounce on supported motors. Both sounds are CC0 Kenney assets. The header
counter also pulses with a rising +1. IME composition alone earns nothing.

Audio uses normal media volume, stays silent at zero, and the phone's volume buttons
control media while tea9 is open. Custom haptics adapt to motor capabilities across phone brands and honor system
preferences. Supported motors use one THUD, while other motors use a framework heavy-impact or
native View fallback. The word card hops vertically with a little stretch and a
soft landing. It shares an interruptible spring with the points badge; the input
and page layout stay in place.

Points are saved in SQLite independently of CPM and can be seen in the profile.
Restarting a story keeps the total; repeating a story can earn more points. The
reward and word bookmark are saved together, and a reward token cannot be counted
twice. There is no spending or unlock mechanic yet. See `design/audio` for the
sound source, license and preview.

## One-minute tests

Switch the stopwatch on at any point, including while composing a word. The current
word and draft stay in place, and the timer appears at **01:00** opposite the
percentage. It stays armed until you insert or replace text, including Japanese IME
composition. Focusing the field, moving the cursor, or deleting text does not start
it. Once started, the countdown keeps running even if you clear the draft. Switching
off continues Free typing immediately and discards the unfinished attempt. Back and Restart also discard an unfinished attempt.

The timer uses monotonic elapsed time and includes time in the background and
activity recreation. If the story ends before the deadline, the test is invalid
and is not added to history or continued into another story. A killed application
cannot resume an active test; completed history and word bookmarks remain saved.

Only completed 60-second attempts are recorded. CPM counts the confirmed hiragana
reading's letters, excluding punctuation. Completed words are locked and counted
once; words completed before the starting point are not credited. A word already
partly typed when new input starts the countdown is excluded from that attempt's
score. The result screen shows CPM, personal best, test count and incorrect
confirmations. Profile plots real saved results with GraphView and lists their dates.
There is no fabricated history.

## Local data and future backend

`data/Tea9Database.kt` uses SQLite for per-story bookmarks and completed tests. Writes
are serialized off the UI thread; unique attempt tokens prevent duplicate results.
`practice/AdditionalStories.kt` contains ten original texts with ordered phrase
readings and English hints, in addition to the original 小さな一歩.
`practice/LeveledStories.kt` adds 30 more original texts, five per difficulty,
with 1,393 annotated chunks. The original 11 stories retain their IDs and bookmarks. Vocabulary level
is provisional, not a certified JLPT classification.

This version has no custom keyboard, accounts, Mandarin, or network requests.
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
story completion, scoring, forward progression and all 41 stories' reading data.
Device coverage includes IME composition/commit, soft and physical Backspace,
mode switching with a draft, carousel boundaries and SQLite persistence.

Verified on 5 November 2026: version 1.6 debug APK build, 28 unit tests, 5 focused
emulator tests on API 37, and lint with zero errors. Focused checks cover bounce
strength/settling with real carousel transitions, rapid retrigger continuity,
disabled animations, media routing and reward scoring. The previous 1.5 full suite
passed 21 device tests. Haptic policy tests cover API 24–37 and supported/unsupported
THUD motors. Test-created emulator state was removed after testing. Physical motor
quality across brands and release-build frame timing have not been measured. The
current GraphView artifact uses Jetifier; migrate it before Android Gradle Plugin 10.
