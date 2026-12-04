package de.gbrown.aoc

object Day02 {

    const val PATTERN = "roygbv"

    fun part1(input: List<String>): Long = calculateDistanceTravelled(input)

    fun part2(input: List<String>): Long {
        val someMap = input.first().groupingBy { it }.eachCount()
        var rearrangedInput = ""
        val rearrangedPattern = "r" + PATTERN.takeLast(PATTERN.length - 1).reversed()
        rearrangedPattern.forEach { color ->
            val count = someMap[color] ?: 0
            rearrangedInput += color.toString().repeat(count)
        }
        println(rearrangedInput)
        return calculateDistanceTravelled(listOf(rearrangedInput))
    }

    private fun calculateDistanceTravelled(input: List<String>): Long {
        var currentPosition = 'r'
        var distanceTravelled = 0L
        input.first().forEach { target ->
            val currentIndex = PATTERN.indexOf(currentPosition)
            val targetIndex = PATTERN.indexOf(target)
            val distance = calculateDistance(targetIndex, currentIndex, PATTERN)
            distanceTravelled += distance
            currentPosition = target
        }
        return distanceTravelled
    }

    private fun calculateDistance(targetIndex: Int, currentIndex: Int, pattern: String): Int {
        val rawDistance = targetIndex - currentIndex
        val distance = if (rawDistance <= 0) rawDistance + pattern.length else rawDistance
        return distance
    }
}

fun main() {
    solve(2, "part 1", Day02::part1)
    solve(2, "part 2", Day02::part2)
}
