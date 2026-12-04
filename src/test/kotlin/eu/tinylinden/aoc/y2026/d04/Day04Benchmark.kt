package eu.tinylinden.aoc.y2026.d04

import eu.tinylinden.aoc.JmhAware
import eu.tinylinden.aoc.pOneInput
import org.openjdk.jmh.annotations.Benchmark

internal open class Day04Benchmark : JmhAware() {

    @Benchmark
    fun partOne() {
        partOne(pOneInput("2026", "04"))
    }

    @Benchmark
    fun partTwo() {
        partTwo(pOneInput("2026", "04"))
    }
}