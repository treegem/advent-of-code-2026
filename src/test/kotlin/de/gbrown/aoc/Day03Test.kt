package de.gbrown.aoc

import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.io.path.exists
import kotlin.test.Test
import kotlin.test.assertEquals

class Day03Test {

    // Paste the example from the puzzle text here
    private val example = """
        
    """.asInput()

    // Fill in once the puzzle accepted your answer -> safe refactoring afterwards
    private val answerPart1: Long? = null
    private val answerPart2: Long? = null

    @Test
    fun `part 1 example 1 square`() {
        val example = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent().asInput()
        assertEquals(1L, Day03.part1(example))
    }

    @Test
    fun `part 1 example 2 squares`() {
        val example = """
            #..#
            .##.
            .##.
            #..#
        """.trimIndent().asInput()
        assertEquals(2L, Day03.part1(example))
    }

    @Test
    fun `part 2 example`() {
        assertEquals(0L, Day03.part2(example))
    }

    @Test
    fun `part 1 real input`() {
        assumeTrue(answerPart1 != null && inputPath(3).exists(), "answer or input not yet known")
        assertEquals(answerPart1, Day03.part1(readInput(3)))
    }

    @Test
    fun `part 2 real input`() {
        assumeTrue(answerPart2 != null && inputPath(3).exists(), "answer or input not yet known")
        assertEquals(answerPart2, Day03.part2(readInput(3)))
    }
}
