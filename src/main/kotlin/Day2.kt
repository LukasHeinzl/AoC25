import java.nio.file.Paths

fun main() {
    val input = Paths.get("src/main/resources/day2.txt").toFile().readText()
    val ranges = input.split(',').map {
        val minMax = it.split('-')
        val min = minMax[0].toLong()
        val max = minMax[1].toLong()
        min..max
    }

    val partOne = ranges.flatMap { range ->
        range.filter {
            val asString = it.toString()
            val first = asString.take(asString.length / 2)
            val second = asString.substring(asString.length / 2)
            first == second
        }
    }.sum()

    println("Part one: $partOne")

    val partTwo = ranges.flatMap { range ->
        range.filter {
            val asString = it.toString()

            (1..asString.length / 2).any { length ->
                asString.chunked(length).distinct().size == 1
            }
        }
    }.sum()

    println("Part two: $partTwo")
}
