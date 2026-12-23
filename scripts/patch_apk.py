"""Apply checked integration hooks to the pinned Bütçem 0.5.2 APK."""
from pathlib import Path
import re
import shutil
import sys

apk = Path(sys.argv[1])
app = apk / 'smali_classes3' / 'tr' / 'hmagr' / 'butcem'
rules = 'Ltr/hmagr/butcem/RepeatRules;'
dialogs = 'Ltr/hmagr/butcem/RepeatDialogs;'


def replace_once(text, before, after):
    if text.count(before) != 1:
        raise ValueError(f"Expected one matching instruction group: {before}")
    return text.replace(before, after, 1)


def edit(path, action):
    text = path.read_text()
    result = action(text)
    if result == text:
        raise ValueError(f"No change in {path}")
    path.write_text(result)


def patch_view_model(text):
    model = 'Ltr/hmagr/butcem/BudgetViewModel;'
    callback = 'Lkotlin/jvm/functions/Function1;'
    for name, args, entry, registers in [
        ('savePlan', 'Ltr/hmagr/butcem/Plan;', 'choosePlan', 'p0, p1, p2'),
        ('saveLimits', 'Ljava/time/YearMonth;Ljava/util/Map;', 'chooseLimits', 'p0, p1, p2, p3'),
    ]:
        signature = f'({args}{callback})V'
        declaration = f'.method public final {name}'
        original = f'{declaration}{signature}'
        wrapper = (f'{original}\n    .locals 0\n'
                   f'    invoke-static {{{registers}}}, {dialogs}->{entry}({model}{args}{callback})V\n'
                   '    return-void\n.end method\n\n')
        text = replace_once(text, original, wrapper + f'{declaration}WithDuration{signature}')
    return text


def patch_plan(text):
    def method(match):
        return ('.method public final occursIn(Ljava/time/YearMonth;)Z\n'
                '    .locals 3\n'
                '    invoke-virtual {p0}, Ltr/hmagr/butcem/Plan;->getStart()Ljava/time/LocalDate;\n'
                '    move-result-object v0\n'
                '    invoke-static {v0}, Ljava/time/YearMonth;->from(Ljava/time/temporal/TemporalAccessor;)Ljava/time/YearMonth;\n'
                '    move-result-object v0\n'
                '    iget-boolean v1, p0, Ltr/hmagr/butcem/Plan;->repeats:Z\n'
                '    iget-object v2, p0, Ltr/hmagr/butcem/Plan;->note:Ljava/lang/String;\n'
                f'    invoke-static {{v0, p1, v1, v2}}, {rules}->occursIn(Ljava/time/YearMonth;Ljava/time/YearMonth;ZLjava/lang/String;)Z\n'
                '    move-result v0\n'
                '    return v0\n.end method')
    text, count = re.subn(r'^\.method public final occursIn\(Ljava/time/YearMonth;\)Z\n.*?^\.end method',
                          method, text, flags=re.M | re.S)
    if count != 1:
        raise ValueError('Expected one plan occurrence method')
    getter = '.method public final getNote()Ljava/lang/String;'
    read = '    iget-object v0, p0, Ltr/hmagr/butcem/Plan;->note:Ljava/lang/String;'
    raw = f'.method public final storedNote()Ljava/lang/String;\n    .locals 1\n{read}\n    return-object v0\n.end method\n\n'
    text = replace_once(text, getter, raw + getter)
    a, b = text.index(getter), text.index('.end method', text.index(getter))
    return (text[:a] + replace_once(text[a:b], read, read +
            f'\n    invoke-static {{v0}}, {rules}->displayNote(Ljava/lang/String;)Ljava/lang/String;\n'
             '    move-result-object v0') + text[b:])


def permit_zero(text):
    return replace_once(text,
        '    if-eqz v11, :cond_22\n\n    const/4 v11, 0x1\n\n    if-gt v11, v4, :cond_21',
        '    if-eqz v11, :cond_22\n\n    const/4 v11, 0x0\n\n    if-gt v11, v4, :cond_21')


def backup_zero(text):
    return replace_once(text,
        '    new-instance v12, Lkotlin/ranges/IntRange;\n\n    const/4 v14, 0x1\n\n'
        '    invoke-direct {v12, v14, v7}, Lkotlin/ranges/IntRange;-><init>(II)V',
        '    new-instance v12, Lkotlin/ranges/IntRange;\n\n    const/4 v14, 0x0\n\n'
        '    invoke-direct {v12, v14, v7}, Lkotlin/ranges/IntRange;-><init>(II)V')


edit(app / 'Plan.smali', patch_plan)
edit(app / 'BudgetViewModel.smali', patch_view_model)
edit(app / 'BudgetViewModel$saveLimits$1.smali', lambda text: replace_once(
    text, 'Lkotlin/collections/MapsKt;->plus(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;',
    f'{dialogs}->mergeLimits(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;'))
edit(app / 'MainActivity.smali', lambda text: replace_once(
    text, '    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V',
    '    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V\n'
    f'    invoke-static {{p0}}, {dialogs}->attach(Landroid/app/Activity;)V'))
edit(app / 'PaymentScreensKt.smali', permit_zero)
edit(app / 'BudgetBackup.smali', backup_zero)
edit(app / 'PaymentScreensKt$RoutineEditor$1.smali', lambda text: replace_once(
    text, r'Ka\u00e7 g\u00fcn \u00f6nce? (1\u201330)', r'Hat\u0131rlatma (0 = son \u00f6deme g\u00fcn\u00fc, 0\u201330)'))

# Package and provider identity keep the prior installation usable for export.
edit(apk / 'AndroidManifest.xml', lambda text:
    text.replace('tr.hmagr.butcem.demo', 'tr.hmagr.butcem').replace(' android:debuggable="true"', ''))
edit(apk / 'apktool.yml', lambda text: replace_once(replace_once(
    text, '  versionCode: 9', '  versionCode: 11'), '  versionName: 0.5.2-demo', '  versionName: 0.5.4'))

logo = Path(__file__).resolve().parent.parent / 'assets' / 'butcem-logo.png'
shutil.copyfile(logo, apk / 'res' / 'drawable-nodpi' / 'ic_launcher.png')
