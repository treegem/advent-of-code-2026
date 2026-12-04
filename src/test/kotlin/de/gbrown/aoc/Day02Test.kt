package de.gbrown.aoc

import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.io.path.exists
import kotlin.test.Test
import kotlin.test.assertEquals

class Day02Test {

    // Paste the example from the puzzle text here
    private val example = """
    rybryb
    """.asInput()

    // Fill in once the puzzle accepted your answer -> safe refactoring afterwards
    private val answerPart1: Long = 3769
    private val answerPart2: Long? = null

    @Test
    fun `part 1 example`() {
        assertEquals(16L, Day02.part1(example))
    }

    @Test
    fun `part 2 example`() {
        assertEquals(32L, Day02.part2(example))
    }

    @Test
    fun `part 1 real input`() {
        assumeTrue(answerPart1 != null && inputPath(2).exists(), "answer or input not yet known")
        assertEquals(answerPart1, Day02.part1(readInput(2)))
    }

    @Test
    fun `part 2 real input`() {
        assumeTrue(answerPart2 != null && inputPath(2).exists(), "answer or input not yet known")
        assertEquals(answerPart2, Day02.part2(readInput(2)))
    }
}
