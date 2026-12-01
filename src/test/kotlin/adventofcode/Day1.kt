package adventofcode

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import kotlin.math.abs

class Day1 {
    @Test
    fun testPart1() {
        val list = buildModelFromInput("/testinput/day-1.txt")
        assertThat(solvePart1(list)).isEqualTo(186276)
    }

    @Test
    fun solvePart1() {
        val list = buildModelFromInput("/realinput/day-1.txt")
        println(solvePart1(list))
    }

    @Test
    fun testPart2() {
        val list = buildModelFromInput("/testinput/day-1.txt")
        assertThat(solvePart2(list)).isEqualTo(193050)
    }

    @Test
    fun solvePart2() {
        val list = buildModelFromInput("/realinput/day-1.txt")
        println(solvePart2(list))
    }

    private fun solvePart1(input: List<Long>): Long {
      return input
          .groupingBy { it }
          .eachCount()
          .mapValues { it.value.toLong() }
          .entries
          .sortedByDescending { it.value }
          .take(3)
          .fold(1L) { acc, e -> acc * e.key }

    }

    private fun solvePart2(input: List<Long>): Long {
        return input
            .groupingBy { it }
            .eachCount()
            .mapValues { it.value.toLong() }
            .entries
            .sortedBy { it.value }
            .take(3)
            .fold(1L) { acc, e -> acc * e.key }

    }

    private fun buildModelFromInput(input: String): List<Long> {
        return  loadStringLines(input).map { it.toLong() }
    }
}
