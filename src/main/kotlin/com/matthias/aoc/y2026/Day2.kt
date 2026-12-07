package com.matthias.aoc.y2026

val waypoints = charArrayOf('o', 'y', 'g', 'b', 'v', 'r')

internal class Day2 {

    fun solvePart1(input: String): Int {
        var currentIndex = waypoints.lastIndex
        var totalDistance = 0
        input.forEach { waypoint ->
            val nextIndex = waypoints.indexOf(waypoint)
            val distance = nextIndex - currentIndex
            totalDistance += if (distance > 0) distance else distance + waypoints.size
            currentIndex = nextIndex
        }
        return totalDistance
    }

    fun solvePart2(input: String): Int {
        val uniqueWaypoints = input.toSet()
        val waypointToWaypointTrips = input.length - uniqueWaypoints.size

        val route = uniqueWaypoints
            .sortedByDescending { waypoints.indexOf(it) }
            .joinToString("")

        return solvePart1(route) + waypointToWaypointTrips * waypoints.size
    }

}

fun main() {
    println(waypoints.sortedWith { w1, w2 -> waypoints.indexOf(w2).compareTo(waypoints.indexOf(w1)) })
}
