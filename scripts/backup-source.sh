#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."

if (( $# != 1 )); then
    printf 'Usage: %s /absolute/path/Budget_APP.bundle\n' "$0" >&2
    exit 2
fi
bundle=$1
if [[ $bundle != /* || -e $bundle ]]; then
    printf 'Use a new, absolute output path for the bundle.\n' >&2
    exit 2
fi
if [[ $(git rev-parse --is-shallow-repository) != false ]]; then
    printf 'A complete Git checkout is required.\n' >&2
    exit 1
fi

source_commit=$(git rev-parse --verify refs/heads/main)
temporary=$(mktemp -d "$(dirname "$bundle")/.butcem-recovery.XXXXXXXX")
trap 'rm -rf -- "$temporary"' EXIT

# Only committed main history and release tags go into the backup.
git bundle create "$temporary/source.bundle" refs/heads/main '--tags=v*'
git bundle verify "$temporary/source.bundle"
git clone --quiet --branch main "$temporary/source.bundle" "$temporary/restored"
test "$(git -C "$temporary/restored" rev-parse HEAD)" = "$source_commit"
(cd "$temporary/restored" && sha256sum -c baseline/SHA256SUMS)
mv -n -- "$temporary/source.bundle" "$bundle"
test ! -e "$temporary/source.bundle"
