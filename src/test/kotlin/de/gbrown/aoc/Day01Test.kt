package de.gbrown.aoc

import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.io.path.exists
import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {

    // Paste the example from the puzzle text here
    private val example = """57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
""".asInput()

    // Fill in once the puzzle accepted your answer -> safe refactoring afterwards
    private val answerPart1: Long = 51261734
    private val answerPart2: Long = 317759715

    @Test
    fun `part 1 example`() {
        assertEquals(186276L, Day01.part1(example))
    }

    @Test
    fun `part 2 example`() {
        assertEquals(193050L, Day01.part2(example))
    }

    @Test
    fun `part 1 real input`() {
        assumeTrue(answerPart1 != null && inputPath(1).exists(), "answer or input not yet known")
        assertEquals(answerPart1, Day01.part1(readInput(1)))
    }

    @Test
    fun `part 2 real input`() {
        assumeTrue(answerPart2 != null && inputPath(1).exists(), "answer or input not yet known")
        assertEquals(answerPart2, Day01.part2(readInput(1)))
    }
}
