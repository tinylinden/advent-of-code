package eu.tinylinden.aoc.y2026.d02

fun partOne(input: String): Long =
    input.map { indexes[it]!! }
        .fold(0 to 0L) { (curr, dist), next -> next to (dist + distances[curr][next]) }
        .second

fun partTwo(input: String): Long =
    input.toCharArray()
        .sortedByDescending { weights[it] }
        .map { indexes[it]!! }
        .fold(0 to 0L) { (curr, dist), next -> next to (dist + distances[curr][next]) }
        .second

private val distances = listOf(
    //     r, o, y, g, b, v
    listOf(6, 1, 2, 3, 4, 5), // r
    listOf(5, 6, 1, 2, 3, 4), // o
    listOf(4, 5, 6, 1, 2, 3), // y
    listOf(3, 4, 5, 6, 1, 2), // g
    listOf(2, 3, 4, 5, 6, 1), // b
    listOf(1, 2, 3, 4, 5, 6), // v
)

private val indexes =
    "roygbv".mapIndexed { idx, chr -> chr to idx }.toMap()

private val weights =
    "oygbvr".mapIndexed { idx, chr -> chr to idx }.toMap()
