package eu.tinylinden.aoc.y2026.d04

fun partOne(input: String): Long =
    input.lines().sumOf { barcode -> findFixLen(barcode) }

fun partTwo(input: String): Long =
    findFixLen(input.replace("\n", ""))

private fun findFixLen(barcode: String): Long =
    (1..barcode.length).first { len ->
        val fix = assembleFix(len, barcode)
        isValid(fix, barcode)
    }.toLong()

private fun assembleFix(len: Int, barcode: String): String {
    val buf = StringBuilder(barcode.take(len))
    barcode.chunked(len).forEach { chunk ->
        for (i in 0..<chunk.length) {
            if (chunk[i] != '?' && buf[i] == '?') buf[i] = chunk[i]
        }
    }
    return buf.toString()
}

private fun isValid(fix: String, barcode: String): Boolean {
    barcode.chunked(fix.length).forEach { chunk ->
        for (i in 0..<chunk.length) {
            if (fix[i] != '?' && chunk[i] != '?' && fix[i] != chunk[i]) return false
        }
    }
    return true
}
