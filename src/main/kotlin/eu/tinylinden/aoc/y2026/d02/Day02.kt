package eu.tinylinden.aoc.y2026.d02

fun partOne(input: String): Long =
    input.waypoints().totalDistance()

fun partTwo(input: String): Long =
    input.waypoints().sortedDescending().totalDistance()

private fun String.waypoints() = map { Waypoint.valueOf("$it") }

private fun List<Waypoint>.totalDistance(): Long =
    fold(Waypoint.r to 0L) { (current, total), next -> next to (total + distance(current, next)) }.second

private fun distance(current: Waypoint, next: Waypoint): Int =
    (next.ordinal - current.ordinal).takeIf { it > 0 } ?: (Waypoint.entries.size - (current.ordinal - next.ordinal))

private enum class Waypoint {
    o, y, g, b, v, r
}