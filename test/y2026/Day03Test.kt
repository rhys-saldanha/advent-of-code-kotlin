package y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class Day03Test {

    @Nested
    inner class CountSquares {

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

    @Nested
    inner class CountRotatedSquares {

        @Test
        fun oneSquare() {
            assertThatCountingRotatedSquares(
                """
                #...#
                .....
                .....
                .....
                #...#
            """
            ).isEqualTo(1)
            assertThatCountingRotatedSquares(
                """
                .#...
                ....#
                .....
                #....
                ...#.
            """
            ).isEqualTo(1)
            assertThatCountingRotatedSquares(
                """
                ..#..
                .....
                #...#
                .....
                ..#..
            """
            ).isEqualTo(1)
            assertThatCountingRotatedSquares(
                """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
            """
            ).isEqualTo(1)
        }

        @Test
        fun manySquares() {
            assertThatCountingRotatedSquares(
                """
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
            """
            ).isEqualTo(6)

            assertThatCountingRotatedSquares(
                """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
            """
            ).isEqualTo(6)

            assertThatCountingRotatedSquares(
                """
                #######
                #######
                #######
                #######
                #######
                #######
                #######
            """
            ).isEqualTo(196)
        }

        private fun assertThatCountingRotatedSquares(map: String) =
            assertThat(
                countRotatedSquares(
                    map.toGrid()
                )
            )
    }
}

fun String.toGrid() = this
    .trimIndent()
    .split("\n")
    .map { it.toList() }