package adventofcode

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day5 {


    @Test
    fun testPart1() {
        assertThat(solvePart1(buildModel(loadStringLines("/testinput/day-5.txt").first()))).isEqualTo(4268)
    }

    @Test
    fun solvePart1() {
        println(solvePart1(buildModel(loadStringLines("/realinput/day-5.txt").first())))
    }

    @Test
    fun testPart2() {
        assertThat(solvePart2(buildModel(loadStringLines("/testinput/day-5.txt").first()))).isEqualTo(35332647)
    }

    @Test
    fun solvePart2() {
        println(solvePart2(buildModel(loadStringLines("/realinput/day-5.txt").first())))
    }

    private fun solvePart1(model: List<Operation>): Long {
        val finalSet = (1..3).fold(setOf("0")) { numbers, _ ->
            numbers.flatMap { n -> model.map { it.process(n) } }.toSet()
        }

        return finalSet.sumOf { it.toLong() }
    }

    private fun solvePart2(model: List<Operation>): Long {
        var currentSet = setOf("0")
        do {
            val newSet = currentSet.flatMap { n-> model.map { it.process(n) } }.toSet()

            if (currentSet == currentSet + newSet) break else currentSet = currentSet + newSet
        } while (true)

        return currentSet.sumOf { it.toLong() }
    }

    //model build
    val numberRegex = Regex("^\\[([0-9])\\]$")
    val multipleRegex = Regex("^\\[\\*([0-9])\\]$")
    val divideRegex = Regex("^\\[\\/([0-9])\\]$")
    val replaceRegex = Regex("^\\[([0-9])->([0-9])\\]$")

    private fun buildModel(buttons: String): List<Operation> {
        return buttons.split(" ").map { buildOperation(it) }
    }

    private fun buildOperation(operation: String): Operation {
        return if (numberRegex.matches(operation)) {
            val number = numberRegex.matchEntire(operation)!!.groups[1]!!.value
            NumberOperation(number)
        } else if (multipleRegex.matches(operation)) {
            val number = multipleRegex.matchEntire(operation)!!.groups[1]!!.value
            MultiplyOperation(number.toInt())

        } else if (divideRegex.matches(operation)) {
            val number = divideRegex.matchEntire(operation)!!.groups[1]!!.value
            DivideOperation(number.toInt())
        } else if (replaceRegex.matches(operation)) {
            val match = replaceRegex.matchEntire(operation)!!
            val source = match.groups[1]!!.value
            val target = match.groups[2]!!.value
            ReplaceOperation(source, target)
        } else if (operation == "[oct]") {
            OctOperation()
        } else if (operation == "[bksp]") {
            BackspaceOperation()
        } else {
            throw IllegalArgumentException("Unknown operation $operation")
        }
    }
    interface Operation {
        fun process(input: String): String
    }

    class NumberOperation(val number: String) : Operation {
        override fun process(input: String): String {
            val result = if (input == "0") number else input + number
            return if (result.length <= 4) result else input
        }
    }
    class DivideOperation(val number: Int) : Operation {
        override fun process(input: String): String {
           val result = input.toLong().div(number).toString()
           return if (result.length <= 4) result else input
        }
    }
    class MultiplyOperation(val number: Int) : Operation {
        override fun process(input: String): String {
            val result = (input.toLong() * number).toString()
            return if (result.length <= 4) result else input
        }
    }

    class ReplaceOperation(val source: String, val target: String) : Operation {
        override fun process(input: String): String {
            return input.replace(source, target)
            //no guard needed
        }
    }
    class OctOperation : Operation {
        override fun process(input: String): String {
            val result = input.toLong().toString(8)
            return if (result.length <= 4) result else input
        }
    }
    class BackspaceOperation : Operation {
        override fun process(input: String): String {
            return if (input.length == 1) "0" else input.substring(0, input.length - 1)
            //no guard needed
        }
    }


}
