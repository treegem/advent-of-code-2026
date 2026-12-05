package de.gbrown.aoc

import java.util.SortedMap

object Day03 {

    fun part1(input: List<String>): Long {
        val allSides = extractAllSides(input)
        return countSquares(allSides, input)
    }

    fun part2(input: List<String>): Long {
        TODO("part 2: ${input.size} lines")
    }

    private fun countSquares(
        allSides: SortedMap<Int, List<Side>>,
        input: List<String>,
    ): Long {
        var squareCounter = 0L
        allSides.forEach { (lineIndex, sides) ->
            val maxAllowedSideLength = input.size - lineIndex
            val allowedSides = sides.filter { it.sideLength <= maxAllowedSideLength }
            allowedSides.forEach { allowedSide ->
                if (allSides[lineIndex + allowedSide.sideLength]?.contains(allowedSide) ?: false) squareCounter++
            }
        }
        return squareCounter
    }

    private fun extractAllSides(input: List<String>): SortedMap<Int, List<Side>> {
        val allSides = mutableMapOf<Int, List<Side>>()
        input.forEachIndexed { lineIndex, line ->
            if (line.count { it == '#' } > 1) {
                val treeIndices = mutableListOf<Int>()
                line.forEachIndexed { charIndex, char ->
                    if (char == '#') {
                        treeIndices.add(charIndex)
                    }
                }
                val sides = mutableListOf<Side>()
                treeIndices.forEachIndexed { index, treeIndex ->
                    val remainingIndices = treeIndices.drop(index + 1)
                    remainingIndices.forEach { remainingIndex ->
                        sides.add(
                            Side(
                                treeIndex,
                                remainingIndex - treeIndex
                            )
                        )
                    }
                }
                allSides[lineIndex] = sides
            }
        }
        return allSides.toSortedMap()
    }
}

private data class Side(val startingIndex: Int, val sideLength: Int)

fun main() {
    solve(3, "part 1", Day03::part1)
    solve(3, "part 2", Day03::part2)
}
