package eu.tinylinden.aoc.y2026.d05

fun partOne(input: String): Long {
    fun part(buttons: Set<Button>, pressCount: Int, screens: Set<String>): Set<String> =
        if (pressCount == 3) {
            screens
        } else {
            part(buttons, pressCount + 1, screens + pressAll(buttons, screens))
        }

    return part(input.buttons(), 0, setOf("0")).sumOf { it.toLong() }
}

fun partTwo(input: String): Long {
    fun part(buttons: Set<Button>, screens: Set<String>): Set<String> {
        val newScreens = pressAll(buttons, screens).filter { screen -> screen.length < 5 }.toSet()
        return if (screens.containsAll(newScreens)) {
            screens
        } else {
            part(buttons, screens + newScreens)
        }
    }

    return part(input.buttons(), setOf("0")).sumOf { it.toLong() }
}

private fun pressAll(buttons: Set<Button>, screens: Set<String>): Set<String> =
    screens.flatMap { screen -> buttons.map { button -> button(screen) } }.toSet()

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