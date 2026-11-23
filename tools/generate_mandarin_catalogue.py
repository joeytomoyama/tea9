"""Generate offline Mandarin data from authored, annotated JSON; no runtime NLP dependency."""
import json
import re
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
source = json.loads((ROOT / 'design/stories/mandarin/annotated.json').read_text())['stories']
assert Counter(s['level'] for s in source) == {level: 3 for level in range(0, 10)}
assert len({s['id'] for s in source}) == 30
assert len({s['text'] for s in source}) == 30
# Verify the reading-enriched JSON still matches the independently edited chunk source.
authored = {}
current = None
for line in (ROOT / 'design/stories/mandarin/texts.txt').read_text().splitlines():
    if not line or line.startswith('#'):
        continue
    if line.startswith('@'):
        level, current, title, english = line[1:].split('|')
        authored[current] = {'level': int(level), 'phrases': []}
    else:
        authored[current]['phrases'].extend(tuple(chunk.split('~')) for chunk in line.split('|'))
assert len(authored) == len(source)
for story in source:
    assert authored[story['id']]['level'] == story['level']
    assert authored[story['id']]['phrases'] == [(p['text'], p['meaning']) for p in story['phrases']]
lines = ['package com.example.tea9.practice', '',
         '/** Original Mandarin texts, grouped by estimated HSK 3.0 reading difficulty. */',
         'internal val mandarinStories = listOf(']
for story in source:
    assert story['id'].startswith('zh-')
    assert story['text'] == ''.join(p['text'] for p in story['phrases'])
    assert story['characters'] == len(story['text'])
    assert len(story['text']) >= (40 if story['level'] == 0 else 150)
    lines.append('    story(' + ', '.join(json.dumps(story[k], ensure_ascii=False)
        for k in ['id', 'title', 'english']) + ', """')
    for p in story['phrases']:
        assert all(p[k] and '|' not in p[k] and '\n' not in p[k] for k in ('text', 'reading', 'meaning'))
        assert re.search('[\u4e00-\u9fff]', p['text'])
        assert not re.search('[\u4e00-\u9fff]', p['reading'])
        lines.append('        ' + '|'.join(p[k] for k in ('text', 'reading', 'meaning')))
    lines.append('    """, difficulty = Difficulty.' + ('ZH_BASIC' if story['level'] == 0 else 'HSK' + str(story['level'])) + '),')
lines.append(')')
(ROOT / 'app/src/main/java/com/example/tea9/practice/MandarinStories.kt').write_text('\n'.join(lines) + '\n')
print('Generated 30 Mandarin texts with complete offline hint data.')
