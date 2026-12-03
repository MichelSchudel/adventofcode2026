package adventofcode

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day3 {

    @Test
    fun testPart1() {
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3a.txt"))).isEqualTo(1)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3b.txt"))).isEqualTo(1)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3c.txt"))).isEqualTo(1)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3d.txt"))).isEqualTo(1)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3e.txt"))).isEqualTo(2)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3f.txt"))).isEqualTo(2)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3g.txt"))).isEqualTo(2)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3h.txt"))).isEqualTo(2)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3i.txt"))).isEqualTo(5)
        assertThat(solvePart1(buildModelFromInput("/testinput/day-3j.txt"))).isEqualTo(30)
    }

    @Test
    fun solvePart1() {
        println(solvePart1(buildModelFromInput("/realinput/day-3.txt")))
    }

    @Test
    fun testPart2() {
        assertThat(solvePart2(buildModelFromInput("/testinput/day-3-part-2a.txt"))).isEqualTo(1)
        assertThat(solvePart2(buildModelFromInput("/testinput/day-3-part-2b.txt"))).isEqualTo(1)
        assertThat(solvePart2(buildModelFromInput("/testinput/day-3-part-2c.txt"))).isEqualTo(1)
        assertThat(solvePart2(buildModelFromInput("/testinput/day-3-part-2d.txt"))).isEqualTo(1)
        assertThat(solvePart2(buildModelFromInput("/testinput/day-3-part-2e.txt"))).isEqualTo(6)
        assertThat(solvePart2(buildModelFromInput("/testinput/day-3-part-2f.txt"))).isEqualTo(6)
        assertThat(solvePart2(buildModelFromInput("/testinput/day-3-part-2g.txt"))).isEqualTo(5)
        assertThat(solvePart2(buildModelFromInput("/testinput/day-3-part-2h.txt"))).isEqualTo(196)
    }

    @Test
    fun solvePart2() {
        println(solvePart2(buildModelFromInput("/realinput/day-3.txt")))
    }

    private fun solvePart1(model: List<Coordinate>): Long {
        val trees = model.filter { it.tree }
        return trees.sumOf { findSquaresAt(it, trees, false) }
    }

    private fun solvePart2(model: List<Coordinate>): Long {
        val trees = model.filter { it.tree }
        return trees.sumOf { findSquaresAt(it, trees, true) }
    }

    private fun findSquaresAt(topLeft: Coordinate, trees: List<Coordinate>, rotating: Boolean): Long {
        val upperRightCorners = when(rotating) {
            false -> trees.filter { ((it.x > topLeft.x && it.y == topLeft.y)) }  // part 1
            true -> trees.filter { ((it.x > topLeft.x && it.y >= topLeft.y)) }  // part 2
        }
        return upperRightCorners.map { squareExists(topLeft, it, trees) }.count { it }.toLong()
    }

    private fun squareExists(topLeft: Coordinate, topRight: Coordinate, trees: List<Coordinate>): Boolean {
        val dx = topRight.x - topLeft.x
        val dy = topRight.y - topLeft.y
        return trees.any{it.x == topLeft.x - dy && it.y == topLeft.y + dx } && trees.any{it.x == topRight.x - dy && it.y == topRight.y + dx }
    }

    data class Coordinate(val x: Int, val y: Int, val tree: Boolean)



    private fun buildModelFromInput(input: String): List<Coordinate> {
        return  loadStringLines(input).flatMapIndexed { y, s -> buildCoordinates(y,s) }
    }

    private fun buildCoordinates(y: Int, s: String): List<Coordinate> {
        return s.mapIndexed { x, ch -> Coordinate(x,y,ch == '#') }
    }

}
