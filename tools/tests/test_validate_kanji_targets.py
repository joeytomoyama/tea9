"""Behavior checks at the curated-list validator's command-line boundary."""
import copy
import json
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

VALIDATOR = Path(__file__).resolve().parents[1] / 'validate_kanji_targets.py'


class KanjiTargetsCliTest(unittest.TestCase):
    def setUp(self):
        self.directory = tempfile.TemporaryDirectory()
        self.addCleanup(self.directory.cleanup)
        self.root = Path(self.directory.name)
        self.candidates = self.root / 'candidates.json'
        self.candidates.write_text(json.dumps([
            {'kanji': '日', 'source_level': 'N5'},
            {'kanji': '月', 'source_level': 'N5'},
        ]))
        self.data = {
            'schema_version': 1, 'version': '1.0.0',
            'entries': [{'kanji': '日', 'level': 'N5', 'targets': [
                {'word': '日曜日', 'reading': 'にちようび'}]}],
            'reviewed_exclusions': [{'kanji': '月', 'reason': 'Fixture exclusion.'}],
            'counts': {level: {'new': int(level == 'N5'), 'cumulative': 1}
                       for level in ('N5', 'N4', 'N3', 'N2', 'N1')},
        }

    def run_validator(self, data=None):
        path = self.root / 'targets.json'
        path.write_text(json.dumps(self.data if data is None else data))
        return subprocess.run(
            [sys.executable, str(VALIDATOR), str(path), '--candidates', str(self.candidates)],
            capture_output=True, text=True, check=False)

    def test_valid_list_succeeds_and_duplicate_assignment_fails(self):
        result = self.run_validator()
        self.assertEqual(result.returncode, 0, result.stderr)
        duplicate = copy.deepcopy(self.data)
        duplicate['entries'].append(copy.deepcopy(duplicate['entries'][0]))
        result = self.run_validator(duplicate)
        self.assertNotEqual(result.returncode, 0)
        self.assertIn('duplicate kanji', result.stderr)

    def test_invalid_level_and_word_reading_targets_fail(self):
        mutations = [
            ('level', 'Very basic', 'invalid level'),
            ('targets', [], '1–3 targets'),
            ('targets', [{'word': '月', 'reading': 'つき'}], 'must contain'),
            ('targets', [{'word': '日', 'reading': ''}], 'nonempty reading'),
            ('targets', [{'word': '日', 'reading': '日'}], 'kana reading'),
            ('targets', [{'word': '日', 'reading': 'ひ'}] * 2, 'duplicate target'),
        ]
        for field, value, message in mutations:
            with self.subTest(message=message):
                data = copy.deepcopy(self.data)
                data['entries'][0][field] = value
                result = self.run_validator(data)
                self.assertNotEqual(result.returncode, 0)
                self.assertIn(message, result.stderr)

    def test_counts_are_computed_from_assignments_in_level_order(self):
        for level, field in [('N5', 'new'), ('N1', 'cumulative')]:
            with self.subTest(level=level, field=field):
                data = copy.deepcopy(self.data)
                data['counts'][level][field] = 99
                result = self.run_validator(data)
                self.assertNotEqual(result.returncode, 0)
                self.assertIn('incorrect counts', result.stderr)

    def test_candidate_inventory_is_partitioned_into_selected_and_excluded(self):
        mutations = [
            ({'entries': [{'kanji': '森', 'level': 'N5', 'targets': [
                {'word': '森', 'reading': 'もり'}]}]}, 'outside OpenJLPT'),
            ({'reviewed_exclusions': []}, 'unreviewed candidates'),
            ({'reviewed_exclusions': [{'kanji': '日', 'reason': 'Overlap.'},
                                     {'kanji': '月', 'reason': 'Fixture.'}]}, 'selected and excluded'),
            ({'reviewed_exclusions': [{'kanji': '月', 'reason': ''}]}, 'exclusion reason'),
        ]
        for changes, message in mutations:
            with self.subTest(message=message):
                result = self.run_validator(dict(self.data, **changes))
                self.assertNotEqual(result.returncode, 0)
                self.assertIn(message, result.stderr)


if __name__ == '__main__':
    unittest.main()
