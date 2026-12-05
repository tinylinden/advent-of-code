package eu.tinylinden.aoc.y2026.d05

import org.paukov.combinatorics3.Generator

fun partOne(input: String): Long {
    val buttons = input.buttons()
    val all = buildSet {
        addAll(buttons.combos(1))
        addAll(buttons.combos(2))
        addAll(buttons.combos(3))
    }

    return all.sumOf { it.toLong() }
}

fun partTwo(input: String): Long = 0

private fun List<Button>.press(): String = fold("0") { acc, btn -> btn(acc) }

private fun Set<Button>.combos(size: Int): Set<String> =
    Generator.permutation(this).withRepetitions(size).map { it.press() }.toSet()

private fun String.buttons(): Set<Button> =
    lines().flatMap { line -> line.split(' ').map { button(it) } }.toSet()

private fun button(input: String): Button =
    when {
        input == "[oct]" -> Button.Oct
        input == "[bksp]" -> Button.Bksp
        input.contains('*') -> Button.Mul(input[2].digitToInt())
        input.contains('/') -> Button.Div(input[2].digitToInt())
        input.contains('>') -> Button.Repl(input[1], input[4])
        else -> Button.Apnd(input[1])
    }

private fun interface Button : (String) -> String {

    @JvmInline
    value class Apnd(val digit: Char) : Button {
        override fun invoke(input: String): String = if (input == "0") "$digit" else "${input}${digit}"
    }

    @JvmInline
    value class Mul(val digit: Int) : Button {
        override fun invoke(input: String): String = "${input.toInt() * digit}"
    }

    @JvmInline
    value class Div(val digit: Int) : Button {
        override fun invoke(input: String): String = "${input.toInt() / digit}"
    }

    data class Repl(val left: Char, val right: Char) : Button {
        override fun invoke(input: String): String = input.replace(left, right)
    }

    data object Oct : Button {
        override fun invoke(input: String): String = input.toInt().toString(8)
    }

    data object Bksp : Button {
        override fun invoke(input: String): String = if (input.length == 1) "0" else input.dropLast(1)
    }

}