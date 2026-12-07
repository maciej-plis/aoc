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
internal class Day1Test {

    private val day1 = Day1()

    @BeforeAll
    fun setup() {
        downloadAocInputFileIfMissing(2026, 1)
    }

    @Test
    fun part1_testInput() {
        val input = readAocInputFile(2026, 1, "part-1-test").readText()

        val output = day1.solvePart1(input.trim())

        assertEquals(186276, output)
    }

    @Test
    fun part1_fullInput() {
        val input = readAocInputFile(2026, 1, "full").readText()

        val output = day1.solvePart1(input.trim())

        assertEquals(126865256, output)
    }

    @Test
    fun part2_testInput() {
        val input = readAocInputFile(2026, 1, "part-2-test").readText()

        val output = day1.solvePart2(input.trim())

        assertEquals(193050, output)
    }

    @Test
    fun part2_fullInput() {
        val input = readAocInputFile(2026, 1, "full").readText()

        val output = day1.solvePart2(input.trim())

        assertEquals(22929900, output)
    }
}
