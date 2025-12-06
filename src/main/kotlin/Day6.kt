import java.nio.file.Paths
import kotlin.math.min

fun main() {
    val input = Paths.get("src/main/resources/day6.txt").toFile().readText()
    val lines = input.split("\n")
    val spacings = lines.last().getDay6Spacing()
    val partOne = spacings.map { CephalopodMath.fromInput(lines, it) }.sumOf { it.getResult() }
    val partTwo = spacings.map { CephalopodMath.fromInputPartTwo(lines, it) }.sumOf { it.getResult() }

    println("Part one: $partOne")
    println("Part two: $partTwo")
}

data class CephalopodMath(val operation: String, val values: List<Long>) {
    fun getResult(): Long {
        return values.reduce { a, b -> if (operation == "+") a + b else a * b }
    }

    companion object {
        fun fromInput(lines: List<String>, range: IntRange): CephalopodMath {
            val values = lines.dropLast(1).map { it.substring(range.first, min(range.last, it.length)).trim().toLong() }
            val operation = lines.last().substring(range.first, min(range.last, lines.last().length)).trim()
            return CephalopodMath(operation, values)
        }

        fun fromInputPartTwo(lines: List<String>, range: IntRange): CephalopodMath {
            val values = range.reversed().filter { it < lines[0].length }.map { position ->
                val valueAsString = lines.dropLast(1).map { it[position] }.joinToString("").trim()
                if (valueAsString.isBlank()) 0 else valueAsString.toLong()
            }.filter { it > 0 }

            val operation = lines.last().substring(range.first, min(range.last, lines.last().length)).trim()
            return CephalopodMath(operation, values)
        }
    }
}

fun String.getDay6Spacing(): List<IntRange> {
    val spacings = mutableListOf<IntRange>()
    var currentStart = -1

    for (i in this.indices) {
        if (this[i] == ' ') continue

        if (currentStart != -1) {
            spacings.add(currentStart until i)
        }

        currentStart = i
    }

    spacings.add(currentStart..this.length + 1)

    return spacings
}