import java.nio.file.Paths

fun main() {
    val input = Paths.get("src/main/resources/day7.txt").toFile().readText()
    val manifold = TachyonManifold.fromInput(input)
    val partOne = manifold.countSplits()
    val partTwo = manifold.countTimelines()

    println("Part one: $partOne")
    println("Part two: $partTwo")
}

data class Point(val x: Int, val y: Int)
data class TachyonManifold(val start: Point, val splitters: List<Point>, val maxY: Int) {
    fun countSplits(): Int {
        var splits = 0
        val beams = mutableListOf(start.x)
        val newBeams = mutableListOf<Int>()
        var currentY = start.y

        while (currentY < maxY) {
            beams.forEach { beamX ->
                if (Point(beamX, currentY) in splitters) {
                    newBeams.add(beamX - 1)
                    newBeams.add(beamX + 1)
                    splits++
                } else {
                    newBeams.add(beamX)
                }
            }

            beams.clear()
            beams.addAll(newBeams.distinct())
            newBeams.clear()
            currentY++
        }

        return splits
    }

    fun countTimelines(
        beamX: Int = start.x,
        currentY: Int = start.y,
        memory: MutableMap<Pair<Int, Int>, Long> = mutableMapOf()
    ): Long {
        if (currentY == maxY) return 1
        if (Pair(beamX, currentY) in memory) return memory[Pair(beamX, currentY)]!!

        if (Point(beamX, currentY) in splitters) {
            val result = countTimelines(beamX - 1, currentY, memory) + countTimelines(beamX + 1, currentY, memory)
            memory[Pair(beamX, currentY)] = result
            return result
        }

        val result = countTimelines(beamX, currentY + 1, memory)
        memory[Pair(beamX, currentY)] = result
        return result
    }

    companion object {
        fun fromInput(input: String): TachyonManifold {
            var start: Point? = null
            val splitters = mutableListOf<Point>()

            input.lines().forEachIndexed { y, line ->
                line.forEachIndexed { x, c ->
                    if (c == 'S') {
                        start = Point(x, y)
                    } else if (c == '^') {
                        splitters.add(Point(x, y))
                    }
                }
            }

            return TachyonManifold(start!!, splitters, input.lines().size)
        }
    }
}