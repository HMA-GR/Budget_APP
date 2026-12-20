#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
repo="$PWD"
tools="$repo/.tool-cache"
mkdir -p "$tools" "$repo/build"
work=$(mktemp -d "$repo/build/rebuild.XXXXXXXX")
trap 'rm -rf -- "$work"' EXIT
sha256sum -c baseline/SHA256SUMS
while read -r name digest url; do
    if [[ ! -f "$tools/$name" ]]; then
        curl --fail --show-error --silent --location --retry 2 "$url" --output "$work/$name"
        printf '%s  %s\n' "$digest" "$work/$name" | sha256sum -c -
        mv "$work/$name" "$tools/$name"
    fi
    printf '%s  %s\n' "$digest" "$tools/$name" | sha256sum -c -
done < scripts/tools.tsv
apk="$repo/baseline/Butcem-0.5.2.apk"
java -jar "$tools/apktool.jar" d -p "$work/framework" -o "$work/app" "$apk"
python3 scripts/patch_apk.py "$work/app"
mkdir -p "$work/classes" "$work/dex"
java -jar "$tools/ecj.jar" -nowarn -source 8 -target 8 -proc:none \
    -cp "$tools/android.jar:$tools/kotlin.jar" -d "$work/classes" \
    scripts/stubs/tr/hmagr/butcem/*.java scripts/stubs/kotlinx/coroutines/flow/*.java \
    src/main/java/tr/hmagr/butcem/*.java
java -cp "$tools/r8.jar" com.android.tools.r8.D8 --min-api 26 --lib "$tools/android.jar" \
    --output "$work/dex" "$work/classes"/tr/hmagr/butcem/Repeat*.class
cp "$work/dex/classes.dex" "$work/app/classes5.dex"
for number in '' 2 4; do
    dex="classes$number.dex"
    unzip -p "$apk" "$dex" > "$work/app/$dex"
    rm -r -- "$work/app/smali${number:+_classes$number}"
done
java -jar "$tools/apktool.jar" b -p "$work/framework" "$work/app" -o "$work/unsigned.apk"
python3 scripts/check_package.py "$apk" "$work/unsigned.apk"
java -jar "$tools/ecj.jar" -nowarn -source 11 -target 11 -proc:none -d "$work/tests" \
    src/main/java/tr/hmagr/butcem/RepeatRules.java src/test/java/tr/hmagr/butcem/RepeatRulesTest.java
java -cp "$work/tests" tr.hmagr.butcem.RepeatRulesTest
mv "$work/unsigned.apk" "$repo/build/Butcem-0.5.3-unsigned.apk"
