## Very basic Mandarin · 1.11

Added three custom introductory texts before HSK 1: 你好 (44 characters),
喝水 (50), and 小猫 (51). The Mandarin catalogue now contains 30 texts; Japanese
retains 71. All new chunks include hand-authored pinyin and English hints.
Very basic is not presented as an official HSK level. Existing text IDs and
bookmark boundaries are unchanged. Generation validates the ten groups of three. Validation: 38 unit tests, 29
emulator tests and zero lint errors. The earlier reward timing test now uses a
controlled clock. Original emulator database and language preference restored.

## Mandarin mode · 1.10

Added 27 original Simplified Chinese texts, three per editorial HSK 3.0 tier 1–9,
with 1,670 contextual English/pinyin annotations. The HSK grouping uses the modern
nine-band framework and current 2025 syllabus; it is not an official graded reader.
The app remembers the language selection and requests ja-JP or zh-CN from the IME.
Composition remains uncommitted until confirmed; Mandarin accepts matching Hanzi,
with pinyin as a hint. Meaning/reading appear at 3/8 seconds; rewards are unchanged.

Automatic progression remains within the language. Mandarin scoring counts Hanzi;
Japanese keeps its kana metric. Profile charts and bests are language-specific.
Points remain shared. Existing Japanese IDs, bookmarks, history and schema 3 remain.
Grammar remains a Figma proposal for both languages.

Validation: 38 unit tests, 29 API 37 emulator tests and zero lint errors. New tests
cover all nine level groups, contextual pinyin, Chinese punctuation, Hanzi scoring,
IME locale/composition, delayed hints, language persistence, bookmarks, graph
filtering, separate records and seamless cross-story timed completion. Real app
menu/hint screenshots were inspected. Original local data and preferences restored.

## Hint width correction · 1.9

Translation and reading now span the padded card width independently of the
three written-word slots. They remain one line and ellipsize only at the card edge.
Word centering, horizontal word motion, reveal timing and reward timing are retained.
The selected grammar design in Figma orders input, grammar note, full story and
navigation inside a scrollable viewport. Grammar runtime behavior is not part of 1.9.
Validation: 31 unit tests, 25 emulator tests, zero lint errors. New device checks
inspect rendered text layout for both fitting and overflowing translations/readings.
The local database was restored and its progress/history/reward rows compared.

## Library expansion · 1.8

The library now contains 71 texts: 10 Very basic, 10 N5, 10 N4, 16 N3,
15 N2 and 10 N1. The 30 additions include short fiction, personal letters,
notices and informational texts about nature, food, observation and design.
Very basic replaces the visible (N6) label. Its five existing texts were simplified
in place, retaining all chunk counts, readings and meanings for saved bookmarks.
The five shorter introductory texts come first. Internal N6 identifiers remain stable.
Validation: 31 host tests and 23 emulator tests pass; lint has zero errors.
The restored local database was compared before and after launching 1.8.
The menu screenshot is in `verification/stories-menu-1.8.png`.

The next section records the earlier 1.7 audit; its original catalogue counts are historical.

# tea9 1.1 · requirements audit

The original eleven stories remain bundled with their existing IDs. Thirty new
stories add five each at (N6), N5, N4, N3, N2 and N1. The resulting groups contain
5, 5, 5, 11, 10 and 5 stories respectively. N6 is our custom starter tier; other
levels are editorial estimates.

| Requirement | Implementation / verification |
| --- | --- |
| Scrollable story cards, grouped easiest to hardest | Fixed profile/brand/stopwatch header, six level links, grouped LazyColumn |
| Direct story selection, continue or restart | SQLite bookmark per stable story ID; Back / Restart side by side |
| Complete offline story hints | All 41 stories have ordered written chunks, hiragana and English hints |
| Smaller natural chunks | 93 existing chunks split; particles, inflections and lexical compounds retained |
| Preserve progress through the chunk revision | SQLite schema-1 migration maps to the same written-text boundary |
| Centered current word, previous/next previews | Fixed-center carousel, leading/trailing ellipses, empty boundary slots, 280 ms animation |
| Reveal hints gradually | Meaning at 3 seconds; hiragana at 8 seconds |
| IME confirmation advances; completed chunks lock | Composition/commit and physical/soft Backspace tests |
| Japanese keyboard preference | ja-JP input language hint, verified through EditorInfo |
| Stopwatch off by default; toggle while typing | Mode switch preserves current draft and position |
| One minute begins only on new input | Insert/replacement/composition starts it; focus or deletion does not |
| No pause | Monotonic countdown continues when draft is cleared or app is backgrounded |
| A minute continues across story boundaries | Same deadline, count, mistakes and attempt token; automatic next story, including timed library wrap |
| Completion does not interrupt typing | Save once, keep draft/composition/focus, continue Free typing; Material 3 score toast opens optional results |
| Personal best notification | First result or strictly greater CPM than previous best; ties are not new records |
| Test results and speed graph | Unique completed attempts in SQLite; confirmed reading CPM; GraphView history |
| Free typing continues to the next available story | Continues in difficulty-sorted order with per-story bookmarks |
| Percentage and progress bar | 0–100% based on completed written text; countdown across from percentage |
| Nine Keys logo and splash | Adaptive/legacy/monochrome launcher assets and light/dark AndroidX splash |
| Future backend | Repository/sync TODOs; no network service required for current features |

Annotated text source: `stories/annotated-stories.json`.
Regenerate Kotlin data with `python tools/generate_story_catalogue.py` from the project root.

Verified on 2 November 2026: APK 1.1, 23 unit tests, 15 API-37 UI tests, zero lint errors.
The installed build was visually checked and existing emulator data restored.
