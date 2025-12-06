import java.nio.file.Paths

fun main() {
    val input = Paths.get("src/main/resources/day3.txt").toFile().readText()
    val banks = input.split("\n")
    val partOne = banks.sumOf { it.maxBankJoltage(2) }
    val partTwo = banks.sumOf { it.maxBankJoltage(12) }

    println("Part one: $partOne")
    println("Part two: $partTwo")
}

fun String.maxBankJoltage(batteryCount: Int): Long {
    val digits = this.map { it.digitToInt().toLong() }
    val joltage = mutableListOf<Long>()
    var lastIndex = -1

    (batteryCount downTo 1).forEach { count ->
        val digitsToConsider = digits.drop(lastIndex + 1).dropLast(count - 1)
        val max = digitsToConsider.max()

        joltage.add(max)
        lastIndex += digitsToConsider.indexOf(max) + 1
    }

    return joltage.joinToString("").toLong()
}