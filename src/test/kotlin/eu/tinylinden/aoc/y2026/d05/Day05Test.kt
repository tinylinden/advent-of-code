package eu.tinylinden.aoc.y2026.d05

import eu.tinylinden.aoc.*
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

@DisplayName("--- Day 5, 2026: Rhythmic Factory ---")
internal class Day05Test {

    @ParameterizedTest
    @MethodSource("testCases")
    fun test(case: String, tested: Tested) {
        runTest(case, tested)
    }

    companion object {
        @JvmStatic
        fun testCases(): Stream<Arguments> = Stream.of(
            eOne("2026", "05") { partOne(it) },
            pOne("2026", "05") { partOne(it) },
            eTwo("2026", "05") { partTwo(it) },
//            pTwo("2026", "05") { partTwo(it) },
        )
    }
}