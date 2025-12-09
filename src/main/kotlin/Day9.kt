import java.nio.file.Paths
import kotlin.math.abs

fun main() {
    val input = Paths.get("src/main/resources/day9.txt").toFile().readText()
    val input2 = "7,1\n" +
            "11,1\n" +
            "11,7\n" +
            "9,7\n" +
            "9,5\n" +
            "2,5\n" +
            "2,3\n" +
            "7,3"
    val redTiles = input.lines().map { it.toPoint() }
    val areas = mutableListOf<Triple<Point, Point, Long>>()

    for(firstIndex in redTiles.indices) {
        val first = redTiles[firstIndex]

        for(secondIndex in (firstIndex + 1) .. redTiles.lastIndex) {
            val second = redTiles[secondIndex]
            areas.add(Triple(first, second, first.area(second)))
        }
    }

    areas.sortByDescending { it.third }
    println("Part one: ${areas.first().third}")
}

fun String.toPoint(): Point {
    val (x, y) = this.split(",").map { it.trim().toInt() }
    return Point(x, y)
}

fun Point.area(other: Point): Long {
    val dx = abs(other.x - x).toLong() + 1
    val dy = abs(other.y - y).toLong() + 1
    return dx * dy
}