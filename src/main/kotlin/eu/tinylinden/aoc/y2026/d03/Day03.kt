package eu.tinylinden.aoc.y2026.d03

import com.google.common.collect.Sets.combinations

fun partOne(input: String): Long = input.forest().countSquares()

fun partTwo(input: String): Long = 0

private typealias ForestMap = List<Set<Int>>

private typealias Forest = List<TreeLine>
private typealias TreePair = Pair<Int, Int>

private data class TreeLine(val trees: Set<Int>) {
    val treePairs: Set<TreePair> =
        if (trees.size < 2) {
            emptySet()
        } else {
            combinations(trees, 2).map { it.first() to it.last() }.toSet()
        }

    fun contains(tp: TreePair) = tp in treePairs
}

private fun Forest.countSquares(): Long {
    fun part(idx: Int, tp: TreePair): Long {
        val width = tp.second - tp.first
        return if (getOrNull(idx + width)?.contains(tp) == true) 1 else 0
    }

    return mapIndexed { idx, tl -> tl.treePairs.sumOf { part(idx, it) } }.sum()
}

private fun String.forest(): Forest =
    lines().map { line ->
        TreeLine(
            trees = line.mapIndexedNotNull { idx, chr -> idx.takeIf { chr == '#' } }.toSet(),
        )
    }
