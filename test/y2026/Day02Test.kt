package y2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class Day02Test {

    @Nested
    inner class Distance {

        @Test
        fun d1() {
            assertThat(distance('r', 'o'))
                .isEqualTo(1)

            assertThat(distance('v', 'r'))
                .isEqualTo(1)
        }

        @Test
        fun d() {
            assertThat(distance('r', 'v'))
                .isEqualTo(5)
        }

        @Test
        fun d6() {
            assertThat(distance('r', 'r'))
                .isEqualTo(6)
        }
    }
}