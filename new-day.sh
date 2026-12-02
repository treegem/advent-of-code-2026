#!/usr/bin/env bash
# Creates DayXX.kt + DayXXTest.kt from template/ and fetches the puzzle input.
#   ./new-day.sh        -> today's day (in December)
#   ./new-day.sh 5      -> day 5
#   ./new-day.sh 5 2025 -> day 5, input of year 2025
set -euo pipefail
cd "$(dirname "$0")"

day="${1:-$(date +%-d)}"
year="${2:-$(sed -n 's/^aoc\.year=//p' gradle.properties)}"
[[ "$day" =~ ^[0-9]+$ ]] && (( 10#$day >= 1 && 10#$day <= 25 )) || { echo "Day must be 1..25, got '$day'" >&2; exit 1; }
day=$((10#$day))
dd=$(printf '%02d' "$day")

main="src/main/kotlin/de/gbrown/aoc/Day${dd}.kt"
test="src/test/kotlin/de/gbrown/aoc/Day${dd}Test.kt"

render() { sed -e "s/DayXX/Day${dd}/g" -e "s/DAY_NUMBER/${day}/g" "$1" > "$2"; echo "created $2"; }

[[ -e "$main" ]] && echo "exists  $main" || render template/DayXX.kt "$main"
[[ -e "$test" ]] && echo "exists  $test" || render template/DayXXTest.kt "$test"

input="inputs/Day${dd}.txt"
if [[ -s "$input" ]]; then
    echo "exists  $input"
elif [[ -f .aoc-session ]]; then
    curl -fsS --cookie "session=$(tr -d '[:space:]' < .aoc-session)" \
        -A "advent-of-code-kotlin template (new-day.sh)" \
        "https://adventofcode.com/${year}/day/${day}/input" -o "$input" \
        && echo "fetched $input" \
        || { rm -f "$input"; echo "could not fetch input (puzzle not unlocked yet or session expired)" >&2; }
else
    echo "no .aoc-session file -> paste the input into $input yourself"
fi

echo "https://adventofcode.com/${year}/day/${day}"
