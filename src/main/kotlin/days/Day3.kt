package org.example.days

import org.example.utils.AdventDay
import org.example.utils.Position
import kotlin.math.min

object Day3 : AdventDay {
    override fun part1(input: List<String>) {
        val allPoints = hashSetOf<Position>()
        input.forEachIndexed { y, s ->
            s.forEachIndexed { x, c ->
                if (c == '#') allPoints.add(Position(x = x, y = y))
            }
        }
        val height = input.size
        var c = 0
        allPoints.forEach { pos ->
            val maxIteration = min(height - pos.x, height - pos.y)
            for (i in 1 until maxIteration) {
                val rt = pos.withOffset(0, i)
                val bl = pos.withOffset(i, 0)
                val br = pos.withOffset(i, i)
                if (
                    rt in allPoints &&
                    bl in allPoints &&
                    br in allPoints
                ) {
                    c++
                }
            }
        }
        print(c)
    }

    override fun part2(input: List<String>) {
        val allPoints = hashSetOf<Position>()
        input.forEachIndexed { y, s ->
            s.forEachIndexed { x, c ->
                if (c == '#') allPoints.add(Position(x = x, y = y))
            }
        }
        val height = input.size
        var c = 0
        allPoints.forEach { pos ->
            val maxA = min(height - pos.x, height - pos.y)
            for (a in 1 until maxA) {
                for (b in 0 until height) {
                    val rt = pos.withOffset(a, b)
                    val bl = pos.withOffset(-b, a)
                    val br = pos.withOffset(a - b, a + b)
                    if (
                        rt in allPoints &&
                        bl in allPoints &&
                        br in allPoints
                    ) {
                        c++
                    }
                }
            }
        }
        print(c)
    }
}