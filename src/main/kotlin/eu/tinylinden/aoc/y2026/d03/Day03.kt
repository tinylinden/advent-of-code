package eu.tinylinden.aoc.y2026.d03

import com.google.common.collect.Sets

fun partOne(input: String): Long {
    val forest = input.forest()
    return Sets.combinations(forest, 2).sumOf { combo ->
        if (sameRow(combo) && containsSquare(combo, forest)) 1L else 0L
    }
}

fun partTwo(input: String): Long {
    val forest = input.forest()
    return Sets.combinations(forest, 2).sumOf { combo ->
        if (containsSquare(combo, forest)) 1L else 0L
    } / 2
}

private typealias Tree = Pair<Int, Int>
private typealias Forest = Set<Tree>

private fun sameRow(tp: Set<Tree>): Boolean = tp.first().first == tp.last().first

private fun containsSquare(tp: Set<Tree>, forest: Forest): Boolean {
    val (ax, ay) = tp.first()
    val (bx, by) = tp.last()
    val dx = bx - ax
    val dy = by - ay

    return Tree(bx - dy, by + dx) in forest && Tree(ax - dy, ay + dx) in forest;
}


private fun String.forest(): Forest =
    lines()
        .flatMapIndexed { row, line ->
            line.mapIndexedNotNull { col, chr ->
                if (chr == '#') Tree(row, col) else null
            }
        }
        .toSet()
