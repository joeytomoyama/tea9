# tea9 core kanji · v1.0.0

[Issue #2](https://github.com/joeytomoyama/tea9/issues/2) delivers a curated target
list, not a story coverage audit or a runtime vocabulary service. `core-v1.json`
is the authored, machine-readable release. It assigns each kanji exactly once and
provides 1–3 selected word/reading pairs. Very basic remains kana-focused and has
no required kanji inventory. Levels are tea9 editorial introduction estimates,
not official JLPT requirements.

## Actual counts

| Introduction level | Budget, new | Actual, new | Actual, cumulative | Difference, new |
| --- | ---: | ---: | ---: | ---: |
| N5 | 100 | 100 | 100 | 0 |
| N4 | 200 | 200 | 300 | 0 |
| N3 | 350 | 350 | 650 | 0 |
| N2 | 350 | 350 | 1,000 | 0 |
| N1 | 1,100 | 1,062 | 2,062 | −38 |

All 2,383 OpenJLPT candidates were considered: 2,062 are selected and 321 are
recorded under `reviewed_exclusions`, with reasons and available source word
suggestions. The N1 shortfall is intentional. Do not replace the deferred names,
restricted spellings, historical or specialist vocabulary just to reach 2,100.
No kanji outside the pinned OpenJLPT candidate inventory have been added.

## Evidence and its limits

The source is [OpenJLPT](https://github.com/evanclan/OpenJLPT/tree/0d1d3410bec90bd4098a7c72de820543cb4f707c),
revision `0d1d3410bec90bd4098a7c72de820543cb4f707c`, dataset 0.3.0.
It contains 84/169/387/398/1,345 kanji at N5/N4/N3/N2/N1. We reviewed its actual
kanji and vocabulary JSON. This revision includes supplementary jōyō candidates;
those are valid OpenJLPT candidates, not tea9 additions. Original level, grade,
newspaper rank and supplementary status are preserved in
`sources/openjlpt-kanji.json`. File hashes and upstream versions are in
`sources/provenance.json`.

Two documented commonness signals inform the decisions:

- [KANJIDIC2](https://www.edrdg.org/wiki/KANJIDIC_Project.html): OpenJLPT's
  snapshot is database 2026-272, created 2026-09-29. `newspaper_rank` is the
  supplied character rank, not a tea9 score. It comes from four years of Mainichi
  newspaper data, favors news and names, and is imprecise near the tail. A missing
  rank is not evidence that a useful word is rare. School grades 1–6 and 8 supply
  an additional daily-use indicator; grade 9 is name-use approval, not proof that
  all words containing the character are names.
- [JMdict](https://www.edrdg.org/wiki/JMdict-EDICT_Dictionary_Project.html):
  the 2026-11-23 English XML, pinned by its compressed SHA-256 in provenance,
  supplies exact word/reading attestation and priority tags. `news1`, `ichi1`,
  `spec1`, `spec2`, and `gai1` are commonness signals; `nfNN` describes newspaper
  word-frequency bands. These are imperfect indicators, not contemporary spoken
  frequency measurements. Newspaper evidence in JMdict overlaps KANJIDIC2;
  these are not two independent corpora. School-use status and lexical utility
  supply additional context. No frequency ranking has been invented.

Each target preserves the JMdict entry ID, spelling and reading priorities,
spelling flags, and the union of sense-level miscellaneous tags. An OpenJLPT
vocabulary ID is included where that exact source pair was used. Dictionary
reading restrictions and no-kanji restrictions were respected when checking
pairs. Sense tags are **entry-wide context**, not labels asserted for the selected
sense: for example an archaic secondary sense does not make 学校 or 先生 archaic.
Likewise, `uk` can describe another sense or variant. Targets were reviewed as
whole words; this is not a list of isolated dictionary on/kun/name readings.

The XML is not vendored in full. The retained per-target facts are the evidence
extract used for this release; a later live download may differ. Some target words
come from JMdict beyond the OpenJLPT vocabulary list; the restriction to OpenJLPT
applies to candidate **kanji**, not to all teaching vocabulary. No sentences,
glosses or exhaustive dictionary reading inventories are reproduced.

## Curation procedure and pilot

First review N5 as a pilot, then apply the same criteria to N4–N1:

1. Start with the source introduction level and inspect actual vocabulary.
   Consider character rank and school-use grade together with dictionary evidence.
2. Prefer ordinary contemporary spelling/reading pairs for daily life,
   communication, work, education, public information and general-interest prose.
   Common spelling **and** reading priority markers help shortlist examples;
   they are not an automatic acceptance rule or a single frequency cutoff.
3. Check the actual word and reading editorially. Reject tempting source-first
   examples such as 東／あずま, 丈夫／じょうふ, or 凝らす／こごらす in favor of
   useful readings. Avoid old/rare/irregular spelling flags and name readings.
4. Keep one strong example when that is sufficient. Add a second target only when
   it demonstrates another useful reading, as in 一つ／ひとつ and 一／いち, or
   月／つき and 月曜日／げつようび. Twelve N5 entries have two targets. There is
   no obligation to reach three examples or introduce every reading.
5. Review low-rank, missing-rank, name-grade, kana-preferred, formal and specialist
   candidates explicitly. Keep a useful exception with notes, or defer it with a
   reason. Do not fill a budget by importing unrelated candidates.

The N5 pilot retains the source's 84 kanji, including useful lower-ranked 誰 and
貼 in 誰／だれ and 貼る／はる. It moves 15 from N4
(`会社手目口足私家買飲駅店新安古`) and 好 from N3 into N5: body parts,
self/home, shopping, transport and simple descriptions. Selected native readings
and everyday compounds take precedence over the first source suggestion.
The pilot established the same spelling/reading evidence format used for later
levels. Higher levels were reviewed only after these pilot choices.

A target word may contain a kanji introduced later. For example 大丈夫 demonstrates
丈 without claiming that every constituent must already be mastered at N5. This
is an inventory of introduction targets, not a prerequisite-complete syllabus or
a story-writing constraint.

## Reassignments

Every changed entry has a note; compare its `level` to `source_level` in the
candidate snapshot. All unmentioned selected entries retain their source level.

| Change | Kanji | Reason |
| --- | --- | --- |
| N4 → N5 (15) | 会社手目口足私家買飲駅店新安古 | N5 pilot: concrete, useful beginner vocabulary |
| N3 → N5 (1) | 好 | 好き as a useful beginner description |
| N3 → N4 (46) | 部耳米取受記活予引所次昨係直両果夫石消番配乗声葉働頭若美横呼達光太客速飛座園具彼冷顔返宿薬覚 | Routine actions, objects, people and communication before abstract N3 material |
| N2 → N3 (10) | 低短軽弱温橋森池星雲 | Concrete descriptions and familiar surroundings |
| N2 → N1 (37) | 党領府軍革武州欧兵湾捜諸航暴占圧爆庁令仏漁訓殿臣炭鉱銅姓膚塔舟畜斬麓稽遡遜 | Formal/public-affairs, specialist, less frequent or restricted vocabulary can wait until adult reading |

The proposed source N2 counter 隻 was excluded rather than deferred: no ordinary
teaching target was established in the reviewed vocabulary. Deferrals are relative
teaching priorities, not claims that the characters never occur earlier.

## Borderline decisions

Examples below explain why no scalar cutoff can replace review. Per-entry notes
and the exclusion ledger preserve the remaining decisions.

- Retain missing-rank 挨/拶 through 挨拶 and 麺 through 麺. These are useful
  contemporary words despite incomplete newspaper rank coverage.
- Retain name-grade 嬉 through 嬉しい, 綺 through 綺麗, and 柚 through 柚子.
  These ordinary words justify the characters without teaching personal names.
  Exclude 弘, 智 and many similar candidates without an established ordinary
  target. Exclude 岡/阪/崎/奈/埼 despite high ranks: reviewed examples lean on
  proper names, so rank alone does not justify inclusion.
- Retain 藤 through 葛藤, not a surname; retain 昭 through the broadly encountered
  era label 昭和 as an explicit exception to the general proper-name policy.
- Retain general-news adult vocabulary such as 訃報, 災禍 and 勃発 even without
  commonness markers on both selected spelling and reading. Entry notes explain
  all such exceptions. Conversely, defer 勅, 詔, 尉 and 帥 despite dictionary
  attestation: imperial language and historical ranks are low-priority here.
- Keep useful ordinary food/nature vocabulary such as 串, 栗 and 鯛. Exclude narrower
  examples such as 萩 and 隼 and kana-preferred 杜撰/宥める. This is a core for
  broad reading, not an exhaustive nature or literary vocabulary.
- Avoid forcing uncommon spellings for everyday spoken words. 玩 uses 玩具／がんぐ,
  rather than requiring 玩具／おもちゃ. 暫 uses 暫定 instead of 暫く, and 弄 uses
  翻弄 instead of 弄る. Kana remains appropriate in many other contexts.
- Exclude source glyphs 𠮟, 頰 and 剝 rather than add noncandidate 叱, 頬 or 剥 to
  meet quotas. This decision concerns the exact inventory, not the usefulness of
  those everyday words. A later source revision can revisit the variants.
- Defer 朕/璽 and restricted scientific/industrial candidates such as 痘/銑.
  Dictionary membership, jōyō status and a newspaper rank do not automatically
  establish practical value. Other exclusions explicitly say when the evidence
  did not establish an ordinary target; they do not claim universal rarity.

## Validation and maintenance

Run from the repository root, with Python 3 and no extra packages or network:

```sh
python3 tools/validate_kanji_targets.py
python3 -m unittest discover -s tools/tests -p 'test_validate_kanji_targets.py'
```

The CLI checks unique assignments, valid levels, 1–3 nonempty kana-reading
pairs, the associated kanji in each word, duplicate pairs, calculated new and
cumulative totals, and a complete disjoint selected/excluded partition of the
pinned candidate inventory. It does not certify usefulness, JLPT level, or word
reading correctness. The latter were checked against the dictionary during
curation. It never inspects story coverage.

To change a decision, edit the authored JSON, update counts and notes, move the
candidate between selection and exclusion as appropriate, and bump `version`.
Keep `schema_version` for format changes. A source refresh must update the pinned
revision, hashes, evidence, license notices and exclusion decisions; do not blindly
regenerate the core from a rank threshold. Exclusion entries should survive a
refresh until evidence justifies reconsideration.

## Attribution and license

This directory's adapted dataset and evidence are **CC BY-SA 4.0**; see
[sources/LICENSE-CC-BY-SA-4.0.txt](sources/LICENSE-CC-BY-SA-4.0.txt) and
[the license](https://creativecommons.org/licenses/by-sa/4.0/). Changes from
OpenJLPT are the selection, exclusions, teaching targets, editorial levels and
notes. Contains data from OpenJLPT and its contributors, Jonathan Waller's JLPT
Resources, and JMdict/KANJIDIC2, property of the Electronic Dictionary Research
and Development Group, used under the [EDRDG licence](https://www.edrdg.org/edrdg/licence.html).
The unchanged [OpenJLPT notice](sources/OPENJLPT-NOTICE.md) also credits Tatoeba;
no Tatoeba sentences are included. This data license does not change the license
of unrelated app code.
