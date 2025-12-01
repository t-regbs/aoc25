package day01

import java.io.File
import kotlin.math.floor

/**
 * Day 1: Secret Entrance
 * https://adventofcode.com/2025/day/1
 */
fun solve() {
    println("Day 1: Secret Entrance")

    val input = readInput()

    val part1Result = part1(input)
    println("Part 1: $part1Result")

     val part2Result = part2(input)
     println("Part 2: $part2Result")
}

fun part1(input: List<String>): Int {
    var zeroCount = 0
    var curValue = 50
    for (line in input) {
        val isRight = line.startsWith("R")
        val rotation = line.drop(1).toInt()
        curValue = if (isRight) {
            (curValue + rotation) % 100
        } else {
            ((curValue - rotation) % 100 + 100) % 100
        }
        if (curValue == 0) {
            zeroCount++
        }
    }
    return zeroCount
}

fun part2(input: List<String>): Int {
    var zeroCount = 0
    var curValue = 50
    for (line in input) {
        val isRight = line.startsWith('R')
        val rotation = line.drop(1).toInt()

        if (isRight) {
            zeroCount += (curValue + rotation) / 100
            curValue = (curValue + rotation) % 100
        } else {
            val high = curValue - 1
            val low = curValue - rotation
            zeroCount += (floor(high / 100.0) - floor((low - 1) / 100.0)).toInt()

            curValue = ((curValue - rotation) % 100 + 100) % 100
        }
    }
    return zeroCount
}

private fun readInput(): List<String> {
    return File("resources/day01/input.txt").readLines()
}

private fun readTestInput(): List<String> {
    return File("resources/day01/test_input.txt").readLines()
}
