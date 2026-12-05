package org.example.days

import org.example.utils.AdventDay
import org.example.utils.numbersRegex

object Day5 : AdventDay {
    override fun part1(input: String) {
        val instructions = input.split(" ")
        val permutations = permutations(instructions, 3)

        val set = mutableSetOf<Int>()
        permutations.forEach { instr ->
            val cc = instr.fold(0) { acc, l ->
                apply(l, acc)
            }
            set.add(cc)
        }

        print(set.sum())
    }

    private fun permutations(operators: List<String>, length: Int): List<List<String>> {
        if (length == 0) return listOf(emptyList())

        val permutations = mutableListOf<List<String>>()
        for (op in operators) {
            val subPermutations = permutations(operators, length - 1)
            for (perm in subPermutations) {
                permutations.add(listOf(op) + perm)
            }
        }
        return permutations
    }

    private fun apply(instruction: String, number: Int, dropBig: Boolean = false): Int {
        val numbers = numbersRegex.findAll(instruction).toList().map { it.value.toInt() }
        val result = when {
            instruction.contains("/") -> number / numbers[0]
            instruction.contains("*") -> number * numbers[0]
            instruction.contains("-") -> number.toString().replace(numbers.first().toString(), numbers[1].toString())
                .toInt()

            instruction == "[oct]" -> number.toString(8).toInt()
            instruction == "[bksp]" -> number / 10

            else -> if (number == 0) numbers[0] else (number.toString() + numbers[0].toString()).toInt()

        }
        return if (dropBig && result.toString().length > 4) number
        else result
    }

    override fun part2(input: String) {
        val instructions = input.split(" ")

        val result = calculateSumSimpler(instructions, true)
        println(result)
    }

    private fun calculateSum(instructions: List<String>, repeats: Int, dropBig: Boolean): Int {
        var result: MutableMap<Int, Int> = mutableMapOf(0 to 1)
        val seen = mutableSetOf<Int>()

        repeat(repeats) {
            val nc = mutableMapOf<Int, Int>()
            result.forEach { (k, v) ->
                instructions.forEach { instr ->
                    val nextNumber = apply(instr, k, dropBig)
                    seen.add(nextNumber)
                    nc[nextNumber] = nc.getOrDefault(nextNumber, 0) + v
                }
            }
            result = nc
        }
        return result.keys.sum()
    }

    private fun calculateSumSimpler(instructions: List<String>, dropBig: Boolean): Int {
        var current = setOf(0)
        val seen = mutableSetOf<Int>()

        while (current.isNotEmpty()) {
            val next = mutableSetOf<Int>()
            current.forEach { v ->
                instructions.forEach { instr ->
                    val nextValue = apply(instr, v, dropBig)
                    if (seen.add(nextValue)) {
                        next.add(nextValue)
                    }
                }
            }
            current = next
        }
        return seen.sum()
    }

}