package org.example.days

import org.example.utils.AdventDay

object Day4 : AdventDay {

    override fun part1(input: List<String>) {
        val result = input.sumOf { line ->
            minInstructions(line)
        }
        print(result)
    }

    override fun part2(input: List<String>) {
        val result = minInstructions(input.joinToString(""))
        print(result)
    }

    private fun minInstructions(input: String): Int {
        for (partSize in 1..input.length) {
            val groups = Array(partSize) { '?' }
            var isValid = true

            for (i in input.indices) {
                if (input[i] == '?') continue

                val gn = i % partSize
                if (groups[gn] == '?') groups[gn] = input[i]
                else if (groups[gn] != input[i]) {
                    isValid = false
                    break
                }
            }

            if (isValid) {
                return partSize
            }
        }
        return input.length
    }
}