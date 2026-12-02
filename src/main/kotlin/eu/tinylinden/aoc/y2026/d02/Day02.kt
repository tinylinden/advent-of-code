package eu.tinylinden.aoc.y2026.d02

fun partOne(input: String): Long =
    input.waypoints().totalDistance()

fun partTwo(input: String): Long =
    input.waypoints().sortedDescending().totalDistance()

private fun String.waypoints() = map { Waypoint.valueOf("$it") }

private fun List<Waypoint>.totalDistance(): Long =
    fold(Waypoint.r to 0L) { (curr, total), next -> next to (total + curr.distanceTo(next)) }.second

private enum class Waypoint {
    o, y, g, b, v, r;

    fun distanceTo(other: Waypoint): Int =
        distanceBetween(this.ordinal, other.ordinal)

    private fun distanceBetween(left: Int, right: Int) =
        (right - left).takeIf { it > 0 } ?: (entries.size - (left - right))
}