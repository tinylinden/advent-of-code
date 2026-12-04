package eu.tinylinden.aoc.y2026.d04

import kotlin.math.min

fun partOne(input: String): Long =
    input.lines().map { barcode(it) }.sumOf { it.fixLen() }

fun partTwo(input: String): Long =
    barcode(input.lines().joinToString(separator = "")).fixLen()

private fun barcode(input: String): Barcode {
    val distinct = input.toCharArray().toSet() - '?'
    return when {
        distinct.size < 2 -> Barcode.Trivial(input)
        input.contains('?') -> Barcode.Bad(input)
        else -> Barcode.Good(input)
    }
}

private sealed interface Barcode {

    fun fixLen(): Long

    @JvmInline
    value class Trivial(val raw: String) : Barcode {
        override fun fixLen(): Long = 1
    }

    @JvmInline
    value class Good(val raw: String) : Barcode {
        override fun fixLen(): Long =
            (2..raw.length).first { len ->
                val fix = raw.take(len)
                raw.chunked(len).all { fix.startsWith(it) }
            }.toLong()
    }

    @JvmInline
    value class Bad(val raw: String) : Barcode {
        override fun fixLen(): Long =
            (2..raw.length).first { len ->
                val fix = fix(len)
                val valid = isValid(fix)
                valid
            }.toLong()

        private fun fix(len: Int): String {
            val buf = StringBuilder(raw.take(len))
            raw.chunked(len).forEach { chunk -> update(buf, chunk) }
            return buf.toString()
        }

        private fun update(buf: StringBuilder, chunk: String) {
            val len = min(buf.length, chunk.length)
            for (i in 0..<len) {
                if (chunk[i] != '?' && buf[i] == '?') buf[i] = chunk[i]
            }
        }

        private fun isValid(fix: String): Boolean =
            raw.chunked(fix.length).all { chunk -> isValid(fix, chunk) }

        private fun isValid(fix: String, chunk: String): Boolean {
            val len = min(fix.length, chunk.length)
            for (i in 0..<len) {
                if (fix[i] != '?' && chunk[i] != '?' && fix[i] != chunk[i]) return false
            }
            return true
        }
    }

}

