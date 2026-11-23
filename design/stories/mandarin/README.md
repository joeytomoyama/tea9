# Mandarin catalogue · HSK 3.0

30 original Simplified Chinese texts: three short Very basic introductions
(44–51 characters), followed by three each at suggested HSK 1–9 reading levels
(153–312 characters). Very basic is a custom introductory tier, not an HSK level. The set mixes everyday fiction, personal letters,
science observations and essays on community, design, translation and records.
All 1,737 chunks include contextual English hints and tone-marked pinyin offline.

## Framework

This catalogue uses the current HSK 3.0 framework and the official 2025 syllabus,
not the legacy six-level HSK 2.0 list. The app labels levels “Around HSK …” because
these are editorial reading estimates, not certified exam practice or a claim that
every word/grammar point belongs to that level's vocabulary list. Advanced HSK
7–9 share an official syllabus; the three separate app groups vary in discourse,
lexical density and abstraction.

Sources checked on 12 November 2026:

- [Official syllabus entry point](https://www.chinesetest.cn/syllabus)
- [Current HSK 3.0 competency descriptions](https://hsk.cn-bj.ufileos.com/3.0/HSK3.0%E8%80%83%E8%AF%95%E8%83%BD%E5%8A%9B%E6%8F%8F%E8%BF%B0.pdf)
- [Ministry of Education: three stages and nine bands](https://www.moe.gov.cn/jyb_xwfb/gzdt_gzdt/s5987/202103/t20210329_523304.html)

## Data and readings

- `texts.txt`: original text chunks and English hints.
- `annotated.json`: bundled source, including complete readings.
- `reading-overrides.json`: contextual pronunciation corrections. Review includes
  干 gān for drying, 长 cháng for length, 种 zhòng for planting, 教 jiāo for teaching,
  grammatical 得/地 and common neutral-tone words.
- `tools/generate_mandarin_catalogue.py`: standard-library-only Kotlin generator.

Pinyin was dictionary-assisted during authoring using
[pypinyin](https://github.com/mozillazg/python-pinyin) (MIT), then context-checked.
The three introductory texts have hand-authored readings. No Python or pronunciation library is required by the app. Readings use dictionary
tones for 一/不 and contextual neutral tones; they are not a transcript of all
connected-speech tone sandhi. Simplified characters are the practice target;
pinyin is a hint, not an alternative scored input.

## App behavior

The language selector is remembered locally. Japanese IDs and bookmarks remain
unchanged; Chinese IDs use the permanent `zh-` namespace. Automatic continuation
and timed attempts stay within the selected language, including timed wraparound.
Meaning appears at 3 seconds and pinyin at 8 seconds. Correct Hanzi IME commits
advance; composition/candidate changes do not. Backspace does not unlock a word.

Mandarin speed counts completed Hanzi characters, excluding punctuation. Japanese
keeps its existing kana-based count. Histories, graphs and personal-best comparisons
are filtered by language, while recall points remain one shared account total.
The two reward tiers, bounce, haptics and media-volume audio apply unchanged.

The OS receives `zh-CN` as the input-language hint. The keyboard decides whether
to honor it; no layout is forced and no keyboard is installed by tea9.
The grammar panel is still a Figma design, as it is for Japanese.
