package y2026

import readLines

fun main() {

    fun part1(input: List<String>): Int {
        val program = listOf('r') + input[0].toCharArray().toList()
        return program.zipWithNext()
            .foldRight(0) { p, acc -> acc + distance(p.first, p.second) }
    }

    fun part2(input: List<String>): Int {
        val program = listOf('r') + input[0].toCharArray().toList()

        val desiredOrder = listOf('r', 'v', 'b', 'g', 'y', 'o').indexMap()

        return program
            .sortedBy { desiredOrder[it] }
            .zipWithNext()
            .foldRight(0) { p, acc -> acc + distance(p.first, p.second) }
    }

    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    check(part2(listOf("rybryb")) == 32)
    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    val input = readLines("y2026/Day02")
    println(part1(input))
    println(part2(input))
}

val WAYPOINT_SEQUENCE: Array<Char> = arrayOf('r', 'o', 'y', 'g', 'b', 'v')

fun distance(current: Char, target: Char): Int =
    if (current == target)
        6
    else
        (WAYPOINT_SEQUENCE.indexOf(target) - WAYPOINT_SEQUENCE.indexOf(current)).mod(WAYPOINT_SEQUENCE.size)

fun <T> Iterable<T>.indexMap(): Map<T, Int> {
    val map = mutableMapOf<T, Int>()
    forEachIndexed { i, v ->
        map[v] = i
    }
    return map
}