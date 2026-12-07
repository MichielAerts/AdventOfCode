package advent2026.day2

import lib.rotate
import lib.runPuzzle
import java.io.File

const val day = 2
val file = File("src/main/resources/advent2026/day${day}/input")

class Puzzle(private val input: List<String>) {
    fun runPart1() {
        val program = input[0].toList()
        val waypoints = "roygbv".toList()
        var currentPosition = 0
        var distanceTraveled = 0
        for (c in program) {
            val nextWaypoints = waypoints.rotate(currentPosition + 1)
            distanceTraveled += nextWaypoints.indexOfFirst { it == c } + 1
            currentPosition = waypoints.indexOfFirst { it == c }
        }
        println(distanceTraveled)
    }

    fun runPart2() {
        val program = input[0].toList()
        val waypoints = "roygbv".toList()
        val order = "rvbgyo".toList()
        var currentPosition = 0
        var distanceTraveled = 0
        for (c in order) {
            val nextWaypoints = waypoints.rotate(currentPosition + 1)
            val count = program.count { it == c }
            if (count == 0) continue
            distanceTraveled += nextWaypoints.indexOfFirst { it == c } + 1
            distanceTraveled += 6 * (count - 1)
            currentPosition = waypoints.indexOfFirst { it == c }
        }
        println(distanceTraveled)
    }
}

fun main() {
    val input = file.readLines()
    val puzzle = Puzzle(input)
    runPuzzle(day, 1) { puzzle.runPart1() }
    runPuzzle(day, 2) { puzzle.runPart2() }
}