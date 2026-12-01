package eu.tinylinden.aoc.y2026.d01

fun dustyShedOne(input: String): Long = solve(input, -1, 3)

fun dustyShedTwo(input: String): Long = solve(input, 1, 3)

private fun solve(input: String, order: Int, n: Int): Long =
    input.lines()
        .map { it.toLong() }
        .groupBy { it }
        .mapValues { (_, group) -> group.size }
        .toList()
        .sortedBy { it.second * order }
        .take(n)
        .map { it.first }
        .reduce { acc, lng -> acc * lng }
