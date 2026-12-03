package y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day03Test {

    @Test
    fun oneSquare() {
        assertThatCountingSquares(
            """
                #...#
                .....
                .....
                .....
                #...#
            """
        ).isEqualTo(1)
        assertThatCountingSquares(
            """
                .#..#
                .....
                .....
                .#..#
                .....
            """
        ).isEqualTo(1)
        assertThatCountingSquares(
            """
                .....
                .....
                .##..
                .##..
                .....
            """
        ).isEqualTo(1)
        assertThatCountingSquares(
            """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """
        ).isEqualTo(1)
    }

    @Test
    fun manySquares() {
        assertThatCountingSquares(
            """
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
            """
        ).isEqualTo(5)

        assertThatCountingSquares(
            """
                #####
                #####
                #####
                #####
                #####
            """
        ).isEqualTo(30)
    }

    private fun assertThatCountingSquares(map: String) =
        assertThat(
            countSquares(
                map.toGrid()
            )
        )
}

fun String.toGrid() = this
    .trimIndent()
    .split("\n")
    .map { it.toList() }