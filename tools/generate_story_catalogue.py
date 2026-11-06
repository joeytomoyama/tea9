"""Generate offline Kotlin story data from the reviewed annotations (standard library only)."""
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
source = json.loads((ROOT / 'design/stories/annotated-stories.json').read_text())
approved = json.loads((ROOT / 'design/stories/difficulty-drafts.json').read_text())
assert len(source['stories']) == 30
assert len({s['appId'] for s in source['stories']}) == 30
lines = ['package com.example.tea9.practice', '',
         '/** Thirty original short stories; reviewed readings and English hints are bundled offline. */',
         'internal val leveledStories = listOf(']
for story, original in zip(source['stories'], approved['stories']):
    assert story['id'] == original['id']
    assert ''.join(p['text'] for p in story['phrases']) == original['text']
    lines.append('    story(' + ', '.join(json.dumps(story[k], ensure_ascii=False)
        for k in ['appId', 'title', 'english']) + ', """')
    for phrase in story['phrases']:
        assert all(phrase[k] and '|' not in phrase[k] for k in ['text', 'reading', 'meaning'])
        assert all('\u3040' <= c <= '\u309f' or c in 'ー、。「」『』' for c in phrase['reading'])
        lines.append('        ' + '|'.join(phrase[k] for k in ['text', 'reading', 'meaning']))
    lines.append('    """, difficulty = Difficulty.' + story['level'] + '),')
lines.append(')')
(ROOT / 'app/src/main/java/com/example/tea9/practice/LeveledStories.kt').write_text('\n'.join(lines) + '\n')
print('Generated 30 stories with complete offline hint data.')
