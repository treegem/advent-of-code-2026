package de.gbrown.aoc

import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.io.path.exists
import kotlin.test.Test
import kotlin.test.assertEquals

class DayXXTest {

    // Paste the example from the puzzle text here
    private val example = """
        
    """.asInput()

    // Fill in once the puzzle accepted your answer -> safe refactoring afterwards
    private val answerPart1: Long? = null
    private val answerPart2: Long? = null

    @Test
    fun `part 1 example`() {
        assertEquals(0L, DayXX.part1(example))
    }

    @Test
    fun `part 2 example`() {
        assertEquals(0L, DayXX.part2(example))
    }

    @Test
    fun `part 1 real input`() {
        assumeTrue(answerPart1 != null && inputPath(DAY_NUMBER).exists(), "answer or input not yet known")
        assertEquals(answerPart1, DayXX.part1(readInput(DAY_NUMBER)))
    }

    @Test
    fun `part 2 real input`() {
        assumeTrue(answerPart2 != null && inputPath(DAY_NUMBER).exists(), "answer or input not yet known")
        assertEquals(answerPart2, DayXX.part2(readInput(DAY_NUMBER)))
    }
}
