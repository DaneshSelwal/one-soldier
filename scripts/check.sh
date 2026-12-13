#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
out=$(mktemp -d)
trap 'rm -r "$out"' EXIT
javac --release 8 -d "$out" scoring/{Vitality,RunScore}.java tests/*.java
for test in VitalityTest RunScoreTest; do
    java -cp "$out" "com.onesoldier.mygame.$test"
done
if [[ ${1:-} == --android ]]; then
    platform="${ANDROID_HOME:?Set ANDROID_HOME}/platforms/android-35/android.jar"
    [[ -r "$platform" ]] || { echo "Android SDK Platform 35 is missing" >&2; exit 1; }
    javac --release 8 -classpath "$platform" -d "$out" scoring/*.java
    echo "All Android extensions compiled"
fi
