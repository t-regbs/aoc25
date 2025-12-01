package dayXX

import java.io.File

/**
 * Day XX: [Title]
 * https://adventofcode.com/2025/day/XX
 */

fun solve() {
    println("Day XX: [Title]")

    val input = readInput()

    val part1Result = part1(input)
    println("Part 1: $part1Result")

    val part2Result = part2(input)
    println("Part 2: $part2Result")
}

fun part1(input: List<String>): Int {
    // TODO: Implement solution
    return 0
}

fun part2(input: List<String>): Int {
    // TODO: Implement solution
    return 0
}

private fun readInput(): List<String> {
    return File("resources/dayXX/input.txt").readLines()
}

private fun readTestInput(): List<String> {
    return File("resources/dayXX/test_input.txt").readLines()
}
