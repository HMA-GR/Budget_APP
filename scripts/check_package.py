"""Validate the APK layout and ensure unmodified compiled code is preserved."""
from pathlib import Path
from struct import unpack_from
from sys import argv
from zipfile import ZipFile

def defined_classes(dex):
    def word(offset):
        return unpack_from("<I", dex, offset)[0]

    strings, types = word(60), word(68)
    for index in range(word(96)):
        type_id = word(word(100) + 32 * index)
        start = word(strings + 4 * word(types + 4 * type_id))
        while dex[start] & 128:
            start += 1
        start += 1
        yield dex[start:dex.index(b"\x00", start)]


with ZipFile(Path(argv[1])) as original, ZipFile(Path(argv[2])) as rebuilt:
    assert rebuilt.testzip() is None
    for name in ('classes.dex', 'classes2.dex', 'classes4.dex'):
        assert original.read(name) == rebuilt.read(name), name
    assert original.read('classes3.dex') != rebuilt.read('classes3.dex')
    helpers = list(defined_classes(rebuilt.read("classes5.dex")))
    assert b"Ltr/hmagr/butcem/RepeatDialogs;" in helpers
    assert b"Ltr/hmagr/butcem/RepeatRules;" in helpers
    assert all(name.startswith((b"Ltr/hmagr/butcem/Repeat", b"Lj$/")) for name in helpers), helpers
    original_icon, = (name for name in original.namelist() if name.endswith('/ic_launcher.png'))
    rebuilt_icon, = (name for name in rebuilt.namelist() if name.endswith('/ic_launcher.png'))
    assert original.read(original_icon) != rebuilt.read(rebuilt_icon), 'Launcher icon did not change'
print('APK package checks passed.')
