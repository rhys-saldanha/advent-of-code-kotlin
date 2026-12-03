package y2026

import common.Grid
import common.values
import readLines

fun main() {
    fun part1(input: List<String>): Long {
        return countSquares(input.map { it.toList() })
    }

    fun part2(input: List<String>): Long {
        return 0
    }

    val testInput = readLines("y2026/Day03_test")
    check(part1(testInput) == 30L)
    check(part2(testInput) == 0L)

    val input = readLines("y2026/Day03")
    println(part1(input))
    println(part2(input))
}


fun countSquares(grid: Grid<Char>): Long {
    val candidateRows = grid.trees()
        .groupBy({ it.y }, { it.x })
        .mapNotNull { (y, xs) ->
            if (xs.size >= 2) y to xs.toSet() else null
        }

    return candidateRows.uniquePairs().sumOf { (rowA, rowB) ->
        val (y1, cols1) = rowA
        val (y2, cols2) = rowB
        val side = kotlin.math.abs(y2 - y1)

        val sharedCols = if (cols1.size <= cols2.size) {
            cols1.filter { it in cols2 }
        } else {
            cols2.filter { it in cols1 }
        }

        val sharedSet = sharedCols.toSet()
        sharedCols.count { x -> (x + side) in sharedSet }.toLong()
    }
}

private fun <T> Grid<T>.trees() = this.values
    .filter { it.second == '#' }
    .map { it.first }

private fun <T> List<T>.uniquePairs(): Sequence<Pair<T, T>> = sequence {
    for (i in indices) {
        for (j in i + 1 until size) {
            yield(this@uniquePairs[i] to this@uniquePairs[j])
        }
    }
}