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
| Early story completion invalidates a test | No saved result until a full 60 seconds; no cross-story timed attempt |
| Test results and speed graph | Unique completed attempts in SQLite; confirmed reading CPM; GraphView history |
| Free typing continues to the next available story | Continues in difficulty-sorted order with per-story bookmarks |
| Percentage and progress bar | 0–100% based on completed written text; countdown across from percentage |
| Nine Keys logo and splash | Adaptive/legacy/monochrome launcher assets and light/dark AndroidX splash |
| Future backend | Repository/sync TODOs; no network service required for current features |

Annotated text source: `stories/annotated-stories.json`.
Regenerate Kotlin data with `python tools/generate_story_catalogue.py` from the project root.

Verified on 2 November 2026: APK 1.1, 23 unit tests, 15 API-37 UI tests, zero lint errors.
The installed build was visually checked and existing emulator data restored.
