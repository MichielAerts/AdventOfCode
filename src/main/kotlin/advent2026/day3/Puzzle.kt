package advent2026.day3

import lib.*
import java.io.File

const val day = 3
val file = File("src/main/resources/advent2026/day${day}/input")

class Puzzle(private val input: List<String>) {
    fun runPart1() {
        val forest = input.to2DGridOfPointsWithValues()
        val pairs = forest.findAllValuesInGrid('#').flatMap { topLeft ->
            val treesToTheRight = topLeft.getView(Direction.RIGHT, forest).filter { it.value == '#' }
            treesToTheRight.map { topRight -> Pair(topLeft, topRight) }
        }
        println(pairs.count { it.isPartOfSquare(forest) })
    }

    fun runPart2() {
        val forest = input.to2DGridOfPointsWithValues() 
        val trees = forest.findAllValuesInGrid('#')
        // check for pairs to the right & up
        val pairs = trees.flatMap { topLeft ->
            val treesUpAndToTheRight = trees.filter { it != topLeft && it.x >= topLeft.x && it.y < topLeft.y }
            treesUpAndToTheRight.map { treeUpAndToTheRight -> Pair(topLeft, treeUpAndToTheRight) }
        }
        val potentialSquares = pairs.associateWith { it.getOppositePair(forest) }
        println(potentialSquares.values.count { it.first?.value == '#' && it.second?.value == '#' })
    }
}

private fun Pair<Point, Point>.getOppositePair(forest: List<List<Point>>): Pair<Point?, Point?> {
    val (bottomLeft, topLeft) = this
    val xDistance = topLeft.x - bottomLeft.x // >0
    val yDistance = bottomLeft.y - topLeft.y // >0
    val topRight = forest.getPoint(topLeft.x + yDistance, topLeft.y + xDistance)
    val bottomRight = forest.getPoint(bottomLeft.x + yDistance, bottomLeft.y + xDistance)
    return Pair(bottomRight, topRight)
}

private fun Pair<Point, Point>.isPartOfSquare(forest: List<List<Point>>): Boolean {
    val (topLeft, topRight) = this
    val distance = topRight.x - topLeft.x
    return forest.getPoint(topLeft.x, topLeft.y + distance)?.value == '#' &&
            forest.getPoint(topLeft.x + distance, topLeft.y + distance)?.value == '#'
}

fun main() {
    val input = file.readLines()
    val puzzle = Puzzle(input)
    runPuzzle(day, 1) { puzzle.runPart1() }
    runPuzzle(day, 2) { puzzle.runPart2() }
}