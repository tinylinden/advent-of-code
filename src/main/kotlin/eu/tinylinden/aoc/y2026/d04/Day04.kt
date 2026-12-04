package eu.tinylinden.aoc.y2026.d04

import kotlin.math.min

fun partOne(input: String): Long =
    input.lines().sumOf { barcode -> findFixLen(barcode) }

fun partTwo(input: String): Long =
    findFixLen(input.lines().joinToString(separator = ""))

private fun findFixLen(barcode: String): Long {
    val distinct = barcode.toCharArray().toSet() - '?'
    if (distinct.size < 2) return 1

    return (2..barcode.length).first { len ->
        val fix = assembleFix(len, barcode)
        isValid(fix, barcode)
    }.toLong()
}

private fun assembleFix(len: Int, barcode: String): String {
    val buf = StringBuilder(barcode.take(len))
    barcode.chunked(len).forEach { chunk ->
        val len = min(buf.length, chunk.length)
        for (i in 0..<len) {
            if (chunk[i] != '?' && buf[i] == '?') buf[i] = chunk[i]
        }
    }
    return buf.toString()
}

private fun isValid(fix: String, barcode: String): Boolean {
    barcode.chunked(fix.length).forEach { chunk ->
        val len = min(fix.length, chunk.length)
        for (i in 0..<len) {
            if (fix[i] != '?' && chunk[i] != '?' && fix[i] != chunk[i]) return false
        }
    }
    return true
}
