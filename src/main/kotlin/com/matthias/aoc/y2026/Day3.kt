package com.matthias.aoc.y2026

import com.matthias.aoc.shared.CharArray2D
import com.matthias.aoc.shared.to2DCharArray

internal class Day3 {

    fun solvePart1(input: String): Int {
        val map = input.to2DCharArray()

        var squares = 0
        for (x in map.indices) {
            for (y in map[x].indices) {
                if (map[x][y] == '.') continue
                squares += countSquaresInMapRegion(map, x, y)
            }
        }

        return squares
    }

    fun solvePart2(input: String): Int {
        val map = input.to2DCharArray()

        var squares = 0
        for (x in map.indices) {
            for (y in map[x].indices) {
                if (map[x][y] == '.') continue
                squares += countSquaresInMapRegionWithAnyRotation(map, x, y)
            }
        }

        return squares
    }

    private fun countSquaresInMapRegion(map: CharArray2D, regionX: Int, regionY: Int): Int {
        var squares = 0
        for (squareSize in 1..(map.lastIndex - regionX)) {
            if (map[regionX + squareSize][regionY] == '.') continue
            if (regionY + squareSize > map[regionX].lastIndex) continue
            if (map[regionX][regionY + squareSize] == '.') continue
            if (map[regionX + squareSize][regionY + squareSize] == '.') continue
            squares++
        }
        return squares
    }

    private fun countSquaresInMapRegionWithAnyRotation(map: CharArray2D, regionX: Int, regionY: Int): Int {
        var squares = 0
        for (squareSize in 1..(map.lastIndex - regionX)) {
            for (rotation in 0..regionX) {
                if (regionY + squareSize + rotation > map[regionX].lastIndex) continue
                if (map[regionX + squareSize][regionY + rotation] == '.') continue
                if (map[regionX - rotation][regionY + squareSize] == '.') continue
                if (map[regionX + squareSize - rotation][regionY + squareSize + rotation] == '.') continue
                squares++
            }
        }
        return squares
    }
}
