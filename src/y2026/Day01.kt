package y2026

import readLines
import kotlin.collections.reduceRight

fun main() {
  fun part1(input: List<String>): Int {
    return input.groupingBy { it }
      .eachCount()
      .entries
      .sortedBy { it.value }
      .takeLast(3)
      .map { it.key.toInt() }
      .reduceRight { x, acc -> acc * x }
  }

  fun part2(input: List<String>): Int {
    return input.groupingBy { it }
      .eachCount()
      .entries
      .sortedBy { it.value }
      .take(3)
      .map { it.key.toInt() }
      .reduceRight { x, acc -> acc * x }
  }

  val testInput = readLines("y2026/Day01_test")
  check(part1(testInput) == 186276)
  check(part2(testInput) == 193050)

  val input = readLines("y2026/Day01")
  println(part1(input))
  println(part2(input))
}