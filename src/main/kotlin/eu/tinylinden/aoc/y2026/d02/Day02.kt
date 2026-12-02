package eu.tinylinden.aoc.y2026.d02

fun partOne(input: String): Long =
    solve(
        input.map { Color.valueOf("$it") }
    )

fun partTwo(input: String): Long =
    solve(
        input.map { Color.valueOf("$it") }.sortedDescending()
    )

private fun solve(input: List<Color>): Long =
    input.fold(Color.r to 0L) { (curr, dist), next -> next to (dist + curr.dist(next)) }.second

enum class Color {
    o, y, g, b, v, r;

    fun dist(other: Color): Int {
        val left = this.ordinal
        val right = other.ordinal

        return when {
            left == right -> 6
            right > left -> right - left
            else -> 6 - (left - right)
        }
    }

}