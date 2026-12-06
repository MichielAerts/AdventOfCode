package advent2026

import lib.product
import lib.runPuzzle
import java.io.File

const val day = 1
val file = File("src/main/resources/advent2026/day${day}/input")

class Puzzle(private val input: List<String>) {
    fun runPart1() {
        println(input.map { it.toInt() }.groupingBy { it }.eachCount().entries
            .sortedByDescending { it.value }.take(3).map { it.key }.product())
    }

    fun runPart2() {
        println(input.map { it.toInt() }.groupingBy { it }.eachCount().entries
            .sortedBy { it.value }.take(3).map { it.key }.product())
    }
}

fun main() {
    val input = file.readLines()
    val puzzle = Puzzle(input)
    runPuzzle(day, 1) { puzzle.runPart1() }
    runPuzzle(day, 2) { puzzle.runPart2() }
}