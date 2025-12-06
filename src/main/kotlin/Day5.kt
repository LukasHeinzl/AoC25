import java.nio.file.Paths

fun main() {
    val input = Paths.get("src/main/resources/day5.txt").toFile().readText()
    val inputParts = input.split("\n\n")
    val ranges = inputParts[0].split("\n").map {
        val minMax = it.split('-')
        val min = minMax[0].toLong()
        val max = minMax[1].toLong()
        min..max
    }
    val ingredientIds = inputParts[1].split("\n").map { it.toLong() }

    val freshCount = ingredientIds.count {
        ranges.any { range -> it in range }
    }

    println("Part one: $freshCount")

    val totalFreshCount = ranges.merge().sumOf { it.last - it.first + 1 }
    println("Part two: $totalFreshCount")
}

// Algorithm credit: https://medium.com/@chetanshingare2991/mastering-the-overlapping-intervals-pattern-in-kotlin-3449b889fdbe
fun List<LongRange>.merge(): List<LongRange> {
    val merged = mutableListOf<LongRange>()
    val list = this.sortedBy { it.first }

    for (range in list) {
        if (merged.isEmpty() || merged.last().last < range.first) {
            merged.add(range)
        } else {
            merged[merged.lastIndex] = merged.last().first..maxOf(merged.last().last, range.last)
        }
    }

    return merged
}