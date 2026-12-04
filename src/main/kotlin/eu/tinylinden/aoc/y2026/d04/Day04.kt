package eu.tinylinden.aoc.y2026.d04

import org.paukov.combinatorics3.Generator

fun partOne(input: String): Long = input.barcodes().sumOf { it.fixLength() }

fun partTwo(input: String): Long = 0

private fun String.barcodes() = lines().map { Barcode(it) }

private data class Barcode(val raw: String) {
    val regex: Regex = raw.replace('?', '.').let { "^$it.*" }.toRegex()
    val distinct: Set<Char> = raw.toCharArray().distinct().filterNot { it == '?' }.toSet()

    fun fixLength(): Long =
        if (distinct.size < 2) {
            1
        } else {
            (2..raw.length).first { fixPossible(it) }.toLong()
        }

    private fun fixPossible(len: Int): Boolean = fixCandidates(len).any { fixValid(it) }

    private fun fixValid(fix: String): Boolean {
        val applied = fix.repeat(raw.length / fix.length + 1)
        return applied.matches(regex)
    }

    private fun fixCandidates(len: Int): Set<String> =
        Generator.permutation(distinct)
            .withRepetitions(len)
            .map { it.joinToString(separator = "") }
            .toSet()

}

