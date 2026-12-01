package eu.tinylinden.aoc.y2026.d01

import eu.tinylinden.aoc.*
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

@DisplayName("--- Day 1, 2026: Dusty Shed ---")
internal class Day01Test {

    @ParameterizedTest
    @MethodSource("testCases")
    fun test(case: String, tested: Tested) {
        runTest(case, tested)
    }

    companion object {
        @JvmStatic
        fun testCases(): Stream<Arguments> = Stream.of(
            eOne("2026", "01") { dustyShedOne(it) },
            pOne("2026", "01") { dustyShedOne(it) },
            eTwo("2026", "01") { dustyShedTwo(it) },
            pTwo("2026", "01") { dustyShedTwo(it) },
        )
    }
}