#!/usr/bin/env bash
set -euo pipefail
umask 077
cd "$(dirname "$0")/.."
: "${BUTCEM_KEYSTORE_B64:?GitHub secret BUTCEM_KEYSTORE_B64 is required}"
: "${BUTCEM_KEYSTORE_PASSWORD:?GitHub secret BUTCEM_KEYSTORE_PASSWORD is required}"
mkdir -p build
work=$(mktemp -d "$PWD/build/signing.XXXXXXXX")
trap 'rm -rf -- "$work"' EXIT
printf '%s' "$BUTCEM_KEYSTORE_B64" | base64 --decode > "$work/signing.p12"
printf '%s' "$BUTCEM_KEYSTORE_PASSWORD" > "$work/password"
unset BUTCEM_KEYSTORE_B64 BUTCEM_KEYSTORE_PASSWORD

shopt -s nullglob
packages=(build/Butcem-*-unsigned.apk)
if (( ${#packages[@]} != 1 )); then
    printf 'Expected exactly one unsigned APK in build/.\n' >&2
    exit 1
fi
name=$(basename "${packages[0]}" -unsigned.apk)
java -cp .tool-cache/apksig.jar scripts/SignApk.java "${packages[0]}" "$work/$name.apk" \
    "$work/signing.p12" "$work/password" > "$work/certificate.txt"
diff -u scripts/android-signer.txt "$work/certificate.txt"

# Preserve the encrypted artifact for manual signing runs.
mkdir -m 700 "$work/gnupg"
{
    printf 'Butcem APK v1:'
    cat "$work/password"
    printf '\n'
} | gpg --batch --homedir "$work/gnupg" --pinentry-mode loopback --passphrase-fd 0 \
    --symmetric --cipher-algo AES256 --output "$work/$name.apk.gpg" "$work/$name.apk"
(cd "$work" && sha256sum "$name.apk" > "$name.apk.sha256")
mkdir -p build/private-release
mv "$work/$name.apk.gpg" "$work/$name.apk.sha256" build/private-release/

if [[ ${PUBLISH_SIGNED_APK:-false} == true ]]; then
    mkdir -p build/public-release
    mv "$work/$name.apk" build/public-release/
fi
