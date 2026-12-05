package adventofcode

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day4 {

    @Test
    fun testPart1() {
        assertThat(loadStringLines("/testinput/day-4.txt").sumOf { solvePart1(it) }).isEqualTo(16)
    }

    @Test
    fun solvePart1() {
        println(loadStringLines("/realinput/day-4.txt").sumOf { solvePart1(it) })
    }

    @Test
    fun testPart2() {
        assertThat(solvePart1("rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r")).isEqualTo(16)
    }

    @Test
    fun solvePart2() {
        val barcodeParts = loadStringLines("/realinput/day-4.txt")
        println(solvePart1(barcodeParts.joinToString("")))
    }

    private fun solvePart1(code: String): Long {
        if (code[0] == '?') {
            return if (code.length == 1) 1 else solvePart1(code.substring(1))
        }

        for (i in 1..<code.length) {
            if (instructionsMatchesInput(code.substring(0, i), code)) {
                return i.toLong()
            }
        }

        return code.length.toLong()
    }

    private fun instructionsMatchesInput(instructions: String, input: String): Boolean {
        val bound = instructions.toCharArray()
        return input.indices.all { i ->
            val idx = i % bound.size
            if (bound[idx] == '?') bound[idx] = input[i]
            input[i] == '?' || input[i] == bound[idx]
        }
    }

}
