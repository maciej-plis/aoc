package com.matthias.aoc.y2026

import com.matthias.aoc.downloadAocInputFileIfMissing
import com.matthias.aoc.readAocInputFile
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS
import kotlin.io.path.readText
import kotlin.test.assertEquals

@TestInstance(PER_CLASS)
internal class Day3Test {

    private val day3 = Day3()

    @BeforeAll
    fun setup() {
        downloadAocInputFileIfMissing(2026, 3)
    }

    @Test
    fun part1_testInput() {
        val input = readAocInputFile(2026, 3, "part-1-test").readText()

        val output = day3.solvePart1(input.trim())

        assertEquals(5, output)
    }

    @Test
    fun part1_fullInput() {
        val input = readAocInputFile(2026, 3, "full").readText()

        val output = day3.solvePart1(input.trim())

        assertEquals(398, output)
    }

    @Test
    fun part2_testInput() {
        val input = readAocInputFile(2026, 3, "part-2-test").readText()

        val output = day3.solvePart2(input.trim())

        assertEquals(196, output)
    }

    @Test
    fun part2_fullInput() {
        val input = readAocInputFile(2026, 3, "full").readText()

        val output = day3.solvePart2(input.trim())

        assertEquals(2076, output)
    }
}
