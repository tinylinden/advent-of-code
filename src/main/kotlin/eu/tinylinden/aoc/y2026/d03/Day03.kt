package eu.tinylinden.aoc.y2026.d03

fun partOne(input: String): Long = input.forest().countSquares { (_, lCol), (_, rCol) -> lCol == rCol }

fun partTwo(input: String): Long = input.forest().countSquares { _, _ -> true }

private typealias Tree = Pair<Int, Int>
private typealias Forest = Set<Tree>

private fun Forest.countSquares(condition: (Tree, Tree) -> Boolean): Long {
    tailrec fun part(curr: Tree, forest: Forest, acc: Long): Long =
        if (forest.size < 3) {
            acc
        } else {
            val next = forest.first()
            part(
                curr = next,
                forest = forest - next,
                acc = acc + forest.count { other ->
                    condition(curr, other) && forest.hasSquare(curr, other)
                }
            )
        }

    val first = first()
    return part(first, this - first, 0)
}

private fun Forest.hasSquare(a: Tree, b: Tree): Boolean {
    val (ax, ay) = a
    val (bx, by) = b
    val dx = bx - ax
    val dy = by - ay

    return Tree(bx - dy, by + dx) in this && Tree(ax - dy, ay + dx) in this;
}

private fun String.forest(): Forest =
    lines()
        .flatMapIndexed { row, line ->
            line.mapIndexedNotNull { col, chr ->
                if (chr == '#') Tree(row, col) else null
            }
        }
        .toSet()
