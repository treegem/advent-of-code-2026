package de.gbrown.aoc

import kotlin.io.path.Path
import kotlin.io.path.exists
import kotlin.io.path.readText
import kotlin.time.measureTimedValue

private fun Int.padded() = toString().padStart(2, '0')

fun inputPath(day: Int) = Path("inputs/Day${day.padded()}.txt")

/** Reads the real puzzle input `inputs/DayXX.txt` as lines (trailing empty line removed). */
fun readInput(day: Int): List<String> {
    val path = inputPath(day)
    check(path.exists()) { "Missing input $path – run ./new-day.sh $day or paste it there." }
    return path.readText().trimEnd('\n').lines()
}

/** Turns a raw multi-line string (e.g. an example from the puzzle text) into lines. */
fun String.asInput(): List<String> = trimIndent().trimEnd('\n').lines()

/** Runs [part] against the real input of [day] and prints the result with its duration. */
fun <T> solve(day: Int, name: String, part: (List<String>) -> T) {
    val input = readInput(day)
    val (result, duration) = measureTimedValue { part(input) }
    println("Day ${day.padded()} $name: $result   ($duration)")
}

/** Splits the input at blank lines into blocks. */
fun List<String>.blocks(): List<List<String>> =
    joinToString("\n").split("\n\n").map { it.lines() }

/** All (possibly negative) integers contained in a string. */
fun String.longs(): List<Long> = Regex("-?\\d+").findAll(this).map { it.value.toLong() }.toList()

fun String.ints(): List<Int> = longs().map { it.toInt() }

data class Point(val x: Int, val y: Int) {
    operator fun plus(o: Point) = Point(x + o.x, y + o.y)
    operator fun minus(o: Point) = Point(x - o.x, y - o.y)
    operator fun times(n: Int) = Point(x * n, y * n)

    fun neighbours4() = Direction.entries.map { this + it.delta }
    fun neighbours8() = (-1..1).flatMap { dy -> (-1..1).map { dx -> Point(x + dx, y + dy) } }.filter { it != this }

    companion object {
        val ORIGIN = Point(0, 0)
    }
}

/** y grows downwards, as in the puzzle texts. */
enum class Direction(val delta: Point) {
    UP(Point(0, -1)), RIGHT(Point(1, 0)), DOWN(Point(0, 1)), LEFT(Point(-1, 0));

    fun turnRight() = entries[(ordinal + 1) % 4]
    fun turnLeft() = entries[(ordinal + 3) % 4]
    fun opposite() = entries[(ordinal + 2) % 4]
}

/** Character grid parsed from lines; `grid[p]` returns null outside the bounds. */
class Grid(val rows: List<String>) {
    val height = rows.size
    val width = rows.firstOrNull()?.length ?: 0

    operator fun get(p: Point): Char? = rows.getOrNull(p.y)?.getOrNull(p.x)
    operator fun contains(p: Point) = p.y in 0 until height && p.x in 0 until width

    val points: Sequence<Point>
        get() = sequence { for (y in 0 until height) for (x in 0 until width) yield(Point(x, y)) }

    fun find(c: Char): Point = points.first { this[it] == c }
    fun findAll(c: Char): List<Point> = points.filter { this[it] == c }.toList()
}

fun List<String>.toGrid() = Grid(this)
