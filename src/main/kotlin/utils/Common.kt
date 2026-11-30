package org.example.utils

fun lcm(a: Long, b: Long): Long {
    return (a / gdc(a, b)) * b
}

private fun gdc(a: Long, b: Long): Long {
    return if (b == 0L) a
    else gdc(b, a % b)
}

/**
 * If we have a string with some length, and we need to get all divisors for such a text
 * we can use this method
 */
fun allDivisors(number: Int): List<Int> {
    return (1..number / 2).filter { number % it == 0 }
}