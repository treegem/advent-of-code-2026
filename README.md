# Advent of Code 2026 – Kotlin

Template repo for solving [Advent of Code](https://adventofcode.com) in Kotlin (JDK 21, Gradle, JUnit 5).

## New day

```bash
./new-day.sh        # today's day
./new-day.sh 5      # day 5
./new-day.sh 5 2025 # day 5 of another year (default: aoc.year in gradle.properties)
```

Creates from `template/`:

| File | Contents |
|------|----------|
| `src/main/kotlin/de/gbrown/aoc/Day05.kt` | `part1` / `part2` + `main()` running the real input |
| `src/test/kotlin/de/gbrown/aoc/Day05Test.kt` | example tests + real-input regression tests |
| `inputs/Day05.txt` | real puzzle input (downloaded, if `.aoc-session` exists) |

### Auto-download of inputs (optional)

Put the value of your `session` cookie from adventofcode.com into `.aoc-session` (gitignored).
Without it, paste the input into `inputs/DayXX.txt` by hand. Inputs are gitignored, since AoC asks not to publish them.

## Workflow

1. Paste the example from the puzzle into `example` in the test and the expected result into `assertEquals`.
2. Implement until the example test is green:
   ```bash
   ./gradlew test --tests '*Day05*'
   ```
3. Solve the real input (or run `main()` from the IDE gutter):
   ```bash
   ./gradlew solve -Pday=5
   ```
4. After AoC accepts the answer, put it into `answerPart1` / `answerPart2`. The real-input tests
   are skipped until then; afterwards they protect refactorings.

## Helpers (`Utils.kt`)

- `readInput(day)`, `"""…""".asInput()`, `solve(day, name, part)`
- `List<String>.blocks()` – split at blank lines
- `String.ints()` / `String.longs()` – all numbers in a line (incl. negative)
- `Point`, `Direction` (y grows downwards), `Grid` (`grid[p]` is `null` outside)
