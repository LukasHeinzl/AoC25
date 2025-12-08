import java.nio.file.Paths

fun main() {
    val input = Paths.get("src/main/resources/day8.txt").toFile().readText()
    val junctionBoxes = input.lines().map { it.toJunctionBox() }
    val pairs = mutableListOf<Triple<JunctionBox, JunctionBox, Long>>()

    for (firstIndex in junctionBoxes.indices) {
        for (secondIndex in (firstIndex + 1)..junctionBoxes.lastIndex) {
            val first = junctionBoxes[firstIndex]
            val second = junctionBoxes[secondIndex]
            pairs.add(Triple(first, second, first distanceTo second))
        }
    }

    pairs.sortBy { it.third }
    var nextCircuitId = 1
    var checkedConnections = 0
    var partOne = 0
    var partTwo = 0L

    for (pair in pairs) {
        if (pair.first.circuitId != -1 && pair.second.circuitId == -1) {
            pair.second.circuitId = pair.first.circuitId
        } else if (pair.first.circuitId == -1 && pair.second.circuitId != -1) {
            pair.first.circuitId = pair.second.circuitId
        } else if (pair.first.circuitId == -1 && pair.second.circuitId == -1) {
            pair.first.circuitId = nextCircuitId++
            pair.second.circuitId = pair.first.circuitId
        } else if (pair.first.circuitId != -1 && pair.second.circuitId != -1) {
            val oldSecond = pair.second.circuitId
            pair.second.circuitId = pair.first.circuitId

            junctionBoxes.filter { it.circuitId == oldSecond }.forEach { it.circuitId = pair.second.circuitId }
        }

        checkedConnections++

        if (checkedConnections == 1000) {
            partOne = junctionBoxes
                .map { it.circuitId }
                .distinct()
                .filter { it != -1 }
                .map { junctionBoxes.count { box -> box.circuitId == it } }
                .sortedDescending()
                .take(3)
                .reduce { acc, i -> acc * i }
        }

        if (junctionBoxes.map { it.circuitId }.distinct().size == 1) {
            partTwo = pair.first.x * pair.second.x
            break
        }
    }

    println("Part one: $partOne")
    println("Part two: $partTwo")
}

fun String.toJunctionBox(): JunctionBox {
    val (x, y, z) = this.split(",").map { it.trim().toLong() }
    return JunctionBox(x, y, z, -1)
}

data class JunctionBox(val x: Long, val y: Long, val z: Long, var circuitId: Int) {
    infix fun distanceTo(other: JunctionBox): Long {
        val dx = this.x - other.x
        val dy = this.y - other.y
        val dz = this.z - other.z
        return dx * dx + dy * dy + dz * dz
    }
}