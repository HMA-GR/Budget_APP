#!/usr/bin/env bash
set -euo pipefail
if (( $# != 2 )); then
    printf 'Usage: %s signing.p12 password-file\n' "$0" >&2
    exit 2
fi
key=$1
password=$2
test -s "$key"
test -s "$password"
repo=HMA-GR/Budget_APP
script_dir=$(cd "$(dirname "$0")" && pwd)
expected=$(sed 's/^Signer SHA-256: //' "$script_dir/android-signer.txt")
actual=$(keytool -exportcert -alias butcem -storetype PKCS12 -keystore "$key" \
    -storepass:file "$password" | sha256sum | cut -d' ' -f1)
if [[ "$actual" != "$expected" ]]; then
    printf 'Signing key does not match the installed Bütçem release.\n' >&2
    exit 1
fi
base64 -w0 < "$key" | gh secret set BUTCEM_KEYSTORE_B64 -R "$repo"
gh secret set BUTCEM_KEYSTORE_PASSWORD -R "$repo" < "$password"
gh secret list -R "$repo"
