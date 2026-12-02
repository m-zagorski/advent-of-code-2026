package org.example.days

import org.example.utils.AdventDay

object Day2 : AdventDay {
    private const val PATTERN = "roygbv"

    override fun part1(input: String) {
        var prevIndex = 0
        val sum = input.sumOf { char -> travel(prevIndex, char).also { prevIndex = PATTERN.indexOf(char) } }
        print(sum)
    }

    override fun part2(input: String) {
        val bestHits = "rvbgyo"

        fun reorder(input: String): String {
            val letters = IntArray(26)
            for (l in input) letters[l - 'a']++

            return buildString(input.length) {
                for (c in bestHits) repeat(letters[c - 'a']) { append(c) }
            }
        }

        val output = reorder(input)

        var prevIndex = 0
        val sum = output.sumOf { char -> travel(prevIndex, char).also { prevIndex = PATTERN.indexOf(char) } }
        print(sum)
    }

    private fun travel(startIndex: Int, target: Char): Int {
        val to = PATTERN.indexOf(target)
        return (to - startIndex + PATTERN.length - 1) % PATTERN.length + 1
    }
}