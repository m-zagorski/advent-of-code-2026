package org.example.days

import org.example.utils.AdventDay

object Day1 : AdventDay {
    override fun part1(input: List<String>) {
        val result = input.mapNotNull { value -> value.toLongOrNull() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { (_, count) -> count }
            .take(3)
            .fold(1L) { acc, (key, _) -> acc * key }
        print(result)
    }

    override fun part2(input: List<String>) {
        val result = input.mapNotNull { value -> value.toLongOrNull() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { (_, count) -> count }
            .take(3)
            .fold(1L) { acc, (key, _) -> acc * key }
        print(result)
    }
}