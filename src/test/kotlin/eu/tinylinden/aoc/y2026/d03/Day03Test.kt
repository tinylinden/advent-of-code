package eu.tinylinden.aoc.y2026.d03

import eu.tinylinden.aoc.*
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

@DisplayName("--- Day 3, 2026: Foggy Forest ---")
internal class Day03Test {

    @ParameterizedTest
    @MethodSource("testCases")
    fun test(case: String, tested: Tested) {
        runTest(case, tested)
    }

    companion object {
        @JvmStatic
        fun testCases(): Stream<Arguments> = Stream.of(
            eOne("2026", "03") { partOne(it) },
            pOne("2026", "03") { partOne(it) },
            eTwo("2026", "03") { partTwo(it) },
            pTwo("2026", "03") { partTwo(it) },
        )
    }
}