"""Validate the offline tea9 core kanji list; does not audit story coverage."""
import argparse
from collections import Counter
import json
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[1]
LEVELS = ('N5', 'N4', 'N3', 'N2', 'N1')


def validate(data, candidates):
    errors = []
    seen = set()
    source_kanji = {entry['kanji'] for entry in candidates}
    for entry in data['entries']:
        kanji = entry['kanji']
        if kanji in seen:
            errors.append(f'duplicate kanji: {kanji}')
        seen.add(kanji)
        if kanji not in source_kanji:
            errors.append(f'{kanji}: outside OpenJLPT candidate inventory')
        if entry['level'] not in LEVELS:
            errors.append(f'{kanji}: invalid level')
        targets = entry['targets']
        if not isinstance(targets, list) or not 1 <= len(targets) <= 3:
            errors.append(f'{kanji}: expected 1–3 targets')
            continue
        pairs = set()
        for target in targets:
            word, reading = target['word'], target['reading']
            if not isinstance(word, str) or not word.strip() or kanji not in word:
                errors.append(f'{kanji}: target word must contain its kanji')
            if not isinstance(reading, str) or not reading.strip():
                errors.append(f'{kanji}: expected nonempty reading')
            elif not re.fullmatch(r'[ぁ-ゖァ-ヺー]+', reading):
                errors.append(f'{kanji}: expected kana reading')
            pair = (word, reading)
            if pair in pairs:
                errors.append(f'{kanji}: duplicate target {pair}')
            pairs.add(pair)
    excluded = set()
    for entry in data['reviewed_exclusions']:
        kanji = entry['kanji']
        if kanji in excluded:
            errors.append(f'{kanji}: duplicate exclusion')
        excluded.add(kanji)
        if not isinstance(entry['reason'], str) or not entry['reason'].strip():
            errors.append(f'{kanji}: expected exclusion reason')
    if seen & excluded:
        errors.append(f'selected and excluded: {sorted(seen & excluded)}')
    if source_kanji - seen - excluded:
        errors.append(f'unreviewed candidates: {sorted(source_kanji - seen - excluded)}')
    if excluded - source_kanji:
        errors.append(f'exclusions outside OpenJLPT: {sorted(excluded - source_kanji)}')
    counts = Counter(entry['level'] for entry in data['entries'])
    cumulative = 0
    for level in LEVELS:
        cumulative += counts[level]
        expected = {'new': counts[level], 'cumulative': cumulative}
        if data['counts'].get(level) != expected:
            errors.append(f'{level}: incorrect counts; expected {expected}')
    return errors


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('data', nargs='?', type=Path,
                        default=ROOT / 'design/kanji/core-v1.json')
    parser.add_argument('--candidates', type=Path,
                        default=ROOT / 'design/kanji/sources/openjlpt-kanji.json')
    args = parser.parse_args()
    try:
        data = json.loads(args.data.read_text(encoding='utf-8'))
        candidates = json.loads(args.candidates.read_text(encoding='utf-8'))
        errors = validate(data, candidates)
    except (OSError, ValueError, KeyError, TypeError) as error:
        print(f'Invalid kanji data: {error}', file=sys.stderr)
        return 1
    if errors:
        print('\n'.join(errors), file=sys.stderr)
        return 1
    print(f"Validated {len(data['entries'])} unique kanji.")
    return 0


if __name__ == '__main__':
    sys.exit(main())
