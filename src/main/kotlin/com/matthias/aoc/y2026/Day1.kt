package com.matthias.aoc.y2026

import com.matthias.aoc.shared.product

internal class Day1 {

    fun solvePart1(input: String): Int {
        return input
            .lineSequence()
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { (_, count) -> count }
            .take(3)
            .map { (id, _) -> id }
            .product()
    }

    fun solvePart2(input: String): Int {
        return input
            .lineSequence()
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { (_, count) -> count }
            .take(3)
            .map { (id, _) -> id }
            .product()
    }
}
