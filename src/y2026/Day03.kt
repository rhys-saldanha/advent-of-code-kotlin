package y2026

import common.Grid
import common.Point
import common.values
import readLines

fun main() {
    fun part1(input: List<String>): Long {
        return countSquares(input.map { it.toList() })
    }

    fun part2(input: List<String>): Long {
        return countRotatedSquares(input.map { it.toList() })
    }

    val input = readLines("y2026/Day03")
    println(part1(input))
    println(part2(input))
}


fun countSquares(grid: Grid<Char>): Long {
    val trees = grid.trees().toHashSet()

    return trees.sumOf { p1 ->
        trees.count { p2 ->
            val dx = p2.x - p1.x
            val dy = p2.y - p1.y

            dx > 0 && dy == 0 &&
                    Point(p1.x, p1.y + dx) in trees &&
                    Point(p2.x, p2.y + dx) in trees
        }.toLong()
    }
}

fun countRotatedSquares(grid: Grid<Char>): Long {
    val trees = grid.trees().toHashSet();

    return trees.sumOf { p1 ->
        trees.count { p2 ->
            val dx = p2.x - p1.x
            val dy = p2.y - p1.y

            dx > 0 && dy >= 0 &&
                    Point(p1.x - dy, p1.y + dx) in trees &&
                    Point(p2.x - dy, p2.y + dx) in trees
        }.toLong()
    }
}

private fun <T> Grid<T>.trees() = this.values
    .filter { it.second == '#' }
    .map { it.first }