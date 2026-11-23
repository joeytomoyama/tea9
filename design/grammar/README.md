# Grammar design exploration · 12 November 2026

[Compare in the original Figma file](https://www.figma.com/design/9L62iI4VaP1KqWJgjNW1gY/tea9?node-id=124-1968)

The comparison board sits to the right of the free typing flow on the first page.
Existing app-flow screens were preserved. These are editable design proposals,
not implemented Android behavior or an interactive prototype.

- Start (124:1975): optional Grammar action, closed by default.
- A (124:2122): compact note below the word; keyboard remains available.
- B (124:2257): expanded word card; keyboard hidden while reading.
- C (124:2316): Material bottom sheet with dictionary form, sentence form and contextual explanation; keyboard hidden.

All examples use 荷物を抱えた女性に道を聞いた。 The た-form 抱えた modifies 女性;
in this context it describes the woman carrying luggage. The typing chunks
抱えた and 女性に remain separate.

Proposed rules awaiting selection: notes open only on request; timer keeps running;
opening a note counts as hint use when it reveals otherwise hidden help; draft is
retained. No automatic explanation interrupts correct typing.

The keyboard is an editable placement schematic adapted from the Material kit;
it is not a keyboard supplied by tea9. The user's own system keyboard remains in use.

`options-comparison.png` is the passing visual review after wrapping and sheet
header corrections. `figma-options.js` records construction, not a migration:
rerunning it would create a second board. Fonts, existing tea9 components and
Material library assets were reused. No reusable grammar component was published.

## Selected A · follow-up

The selected quick-note screen (124:2122) now orders the carousel, Japanese input,
grammar note, full rain story and Back/Restart. The body is inside a vertically
scrollable viewport (133:1233), keeping the illustrative keyboard visible; the full
story text is 133:1232. The other options remain as comparison material.

The shared carousel master (12:184) now gives translation and reading 318 px,
within the 350 px card's padding, independently of its 166 px center-word slot.
An extended translation in A demonstrates the available width. The passing
review image is `selected-A-comparison.png`.

The grammar panel remains a Figma design. The full-width hint correction is
implemented in Android version 1.9; grammar metadata and runtime behavior have
not been added to the app in this follow-up.
