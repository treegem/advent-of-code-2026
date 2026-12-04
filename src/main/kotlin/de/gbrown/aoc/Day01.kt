package de.gbrown.aoc

object Day01 {

    fun part1(input: List<String>): Long =
        input.sortEntriesByAbundance()
            .take(3)
            .productOfKeys()

    fun part2(input: List<String>): Long =
        input.sortEntriesByAbundance()
            .takeLast(3)
            .productOfKeys()

    private fun List<String>.sortEntriesByAbundance(): List<Map.Entry<Int, Int>> = groupBy { it.toInt() }
        .mapValues { it.value.size }
        .entries
        .sortedByDescending { it.value }

    private fun List<Map.Entry<Int, Int>>.productOfKeys(): Long =
        map { it.key.toLong() }
            .fold(1L) { acc, i -> acc * i }
}

fun main() {
    solve(1, "part 1", Day01::part1)
    solve(1, "part 2", Day01::part2)
}
