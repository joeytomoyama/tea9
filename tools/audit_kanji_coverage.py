"""Count curated kanji in the written bodies of the bundled Japanese stories."""
import argparse
from collections import Counter
import json
from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[1]
PRACTICE = ROOT / 'app/src/main/java/com/example/tea9/practice'


def audit():
    catalogue = json.loads((ROOT / 'design/stories/annotated-stories.json').read_text())
    core = json.loads((ROOT / 'design/kanji/core-v1.json').read_text())
    stories = [(s['level'], ''.join(p['text'] for p in s['phrases']))
               for s in catalogue['stories']]

    # The original stories predate the authored JSON catalogue.
    originals = (PRACTICE / 'AdditionalStories.kt').read_text()
    n3_ids = set(re.findall(r'"([^"]+)"', re.search(r'^\s*(.*) -> Difficulty.N3$', originals, re.M)[1]))
    for story_id, rows in re.findall(r'story\("([^"]+)", "[^"]+", "[^"]+", """(.*?)"""', originals, re.S):
        stories.append(('N3' if story_id in n3_ids else 'N2',
                        ''.join(row.strip().split('|')[0] for row in rows.splitlines())))
    first = (PRACTICE / 'Story.kt').read_text().split('val firstStory = Story(', 1)[1]
    stories.append(('N2', ''.join(re.findall(r'StoryPhrase\("([^"]+)"', first))))

    frequencies = {level: Counter() for level in core['counts']}
    story_counts = Counter()
    for level, body in stories:
        story_counts[level] += 1
        if level in frequencies:
            frequencies[level].update(body)

    for level, counts in frequencies.items():
        targets = {entry['kanji']: counts[entry['kanji']] for entry in core['entries']
                   if int(entry['level'][1:]) >= int(level[1:])}
        yield level, story_counts[level], targets


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--details', action='store_true', help='List all kanji below five uses')
    args = parser.parse_args()
    for level, stories, targets in audit():
        missing = sum(count == 0 for count in targets.values())
        rare = sum(0 < count < 5 for count in targets.values())
        print(f'{level}: {stories} stories, {len(targets)} targets, {missing} missing, {rare} at 1–4')
        if args.details:
            for count in range(5):
                print(f'  {count}: ' + ''.join(k for k, n in targets.items() if n == count))
