package adventofcode

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day2 {

    val waypoints = "roygbv"

    @Test
    fun testPart1() {
        assertThat(solvePart1('r', "obbvb")).isEqualTo(16)
        assertThat(solvePart1('r',"roygbv")).isEqualTo(11)
        assertThat(solvePart1('r',"vbgyor")).isEqualTo(30)
        assertThat(solvePart1('r',"vvvvvv")).isEqualTo(35)
    }

    @Test
    fun solvePart1() {
        val list = loadStringLines("/realinput/day-2.txt")
        println(solvePart1('r',list[0]))
    }

    @Test
    fun testPart2() {
        assertThat(solvePart2('r', "rybryb")).isEqualTo(32)
        assertThat(solvePart2('r', "vrvbvg")).isEqualTo(33)
        assertThat(solvePart2('r', "groovyyoyo")).isEqualTo(55)
        assertThat(solvePart2('r', "roygbvroygbvroygbv")).isEqualTo(103)
    }

    @Test
    fun solvePart2() {
        val list = loadStringLines("/realinput/day-2.txt")
        println(solvePart2('r',list[0]))
    }

    private fun solvePart1(startingPosition: Char, input: String): Long {
        return (startingPosition + input).zipWithNext().sumOf { (a, b) -> calcDistance(a, b) }
    }

    private fun solvePart2(startingPosition: Char, input: String): Long {
        var currentInput = input
        var distanceTraveled = 0L
        var currentPosition = startingPosition
        while (currentInput.isNotEmpty()) {
            val set = currentInput.toSet()
            val furthestCurrentWaypoint = set.map { Pair(it, calcDistance(currentPosition, it)) }.maxBy { it.second }
            distanceTraveled += furthestCurrentWaypoint.second
            currentInput = currentInput.replaceFirst(furthestCurrentWaypoint.first.toString(), "")
            currentPosition = furthestCurrentWaypoint.first
        }
        return distanceTraveled
    }

    private fun calcDistance(currentPosition: Char, targetPosition: Char): Long {
        val currentIndex = waypoints.indexOf(currentPosition)
        val targetIndex = waypoints.indexOf(targetPosition)
        if (targetIndex > currentIndex) return (targetIndex - currentIndex).toLong()
        return (waypoints.length - (currentIndex - targetIndex)).toLong()
    }



}
