"""Extract tea9's offline lookup fields from an official KANJIDIC2 XML snapshot."""

import argparse
import gzip
from pathlib import Path
import unicodedata
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
OUTPUT = ROOT / 'app/src/main/assets/kanjidic2/entries.tsv'


def join_values(elements):
    values = dict.fromkeys(element.text for element in elements if element.text)
    if any(any(separator in value for separator in '\t\r\n|') for value in values):
        raise ValueError(f'Unsupported dictionary separator in {list(values)}')
    return '|'.join(values)


def generate(source):
    open_xml = gzip.open if source.suffix == '.gz' else open
    with open_xml(source, 'rb') as stream:
        dictionary = ET.parse(stream).getroot()
    if dictionary.tag != 'kanjidic2':
        raise ValueError('Expected a KANJIDIC2 XML file')

    version = dictionary.findtext('header/database_version')
    rows = [f'# KANJIDIC2 {version}, adapted by tea9. See NOTICE.txt for attribution and license.']
    characters = sorted(dictionary.findall('character'), key=lambda entry: entry.findtext('literal'))
    if not characters:
        raise ValueError('KANJIDIC2 has no character entries')

    for entry in characters:
        character = entry.findtext('literal')
        radical_number = int(entry.findtext('radical/rad_value[@rad_type="classical"]'))
        stroke_count = int(entry.findtext('misc/stroke_count'))
        if len(character) != 1 or not 1 <= radical_number <= 214 or stroke_count <= 0:
            raise ValueError(f'Invalid dictionary character, radical or stroke count: {character}')
        # Unicode lists the Kangxi radicals in dictionary order. NFKC gives the ordinary glyph.
        radical = unicodedata.normalize('NFKC', chr(0x2F00 + radical_number - 1))
        meanings = join_values(element for element in entry.findall('reading_meaning/rmgroup/meaning')
                               if element.get('m_lang', 'en') == 'en')
        on_readings = join_values(entry.findall('reading_meaning/rmgroup/reading[@r_type="ja_on"]'))
        kun_readings = join_values(entry.findall('reading_meaning/rmgroup/reading[@r_type="ja_kun"]'))
        rows.append('\t'.join((character, meanings, on_readings, kun_readings, radical, str(stroke_count))))

    return '\n'.join(rows) + '\n'


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('source', type=Path, help='Official kanjidic2.xml or kanjidic2.xml.gz')
    args = parser.parse_args()
    OUTPUT.write_text(generate(args.source), encoding='utf-8', newline='\n')
