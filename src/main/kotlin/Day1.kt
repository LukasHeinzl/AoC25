import java.nio.file.Paths
import kotlin.math.abs
import kotlin.math.sign

fun main() {
    val input = Paths.get("src/main/resources/day1.txt").toFile().readText()
    val lines = input.split("\n")
    val rotations = lines.map { it.toDay1Rotation() }
    var dial = 50
    var hitZero = 0
    var skippedZero = 0

    for (rotation in rotations) {
        val delta = sign(rotation.toDouble()).toInt()

        for (unused in 1..abs(rotation)) {
            dial += delta

            if (dial < 0) dial = 99
            if (dial > 99) dial = 0
            if (dial == 0) {
                skippedZero++
                println("Skipped zero on rotation $rotation")
            }
        }

        if (dial == 0) hitZero++
        println("Dial after rotation $rotation: $dial")
    }

    println("Part one: $hitZero")
    println("Part two: $skippedZero")
}

fun String.toDay1Rotation(): Int {
    val direction = this[0]
    val distance = this.substring(1).toInt()
    return when (direction) {
        'R' -> distance
        'L' -> -distance
        else -> throw IllegalArgumentException("Invalid direction: $direction")
    }
}