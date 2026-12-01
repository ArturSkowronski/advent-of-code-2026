# Advent of Code 2026 in Kotlin

- One file per day: `src/DayNN.kt` with a top-level `main()` holding `part1` and `part2`. Shared helpers go in `src/Utils.kt`.
- Inputs live next to the sources: `src/DayNN.txt` (real input) and `src/DayNN_test.txt` (example from the puzzle text). They are gitignored and must stay out of the repository; puzzle inputs are not redistributable.
- Never fetch puzzle text or inputs from adventofcode.com automatically. Ask for the input to be pasted into the file.
- Check the example first: assert the expected example answer with `check(...)` before printing the real answer.
- Compile with `./gradlew compileKotlin --console=plain -q`. Run a day with `./gradlew run -Pday=01 --console=plain -q`.
- Standard library only unless asked otherwise. Use `Long` when counts or sums can exceed `Int`.
- Do not solve a puzzle unless asked; when asked for a hint, give a hint rather than the solution.
