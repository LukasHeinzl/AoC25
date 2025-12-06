import java.nio.file.Paths

fun main() {
    val input = Paths.get("src/main/resources/day4.txt").toFile().readText()
    val lines = input.split("\n")
    val grid = lines.map { line -> line.map { it == '@' } }

    val partOne = collectRolls(grid, false)
    val partTwo = collectRolls(grid, true)

    println("Part one: $partOne")
    println("Part two: $partTwo")
}

fun <T> List<List<T>>.deepToMutableList(): MutableList<MutableList<T>> = this.map { it.toMutableList() }.toMutableList()

fun collectRolls(grid: List<List<Boolean>>, partTwo: Boolean): Int {
    var count = 0
    var roundCount = 1
    var currentGrid = grid.deepToMutableList()
    var nextGrid = currentGrid.deepToMutableList()

    while (roundCount > 0) {
        roundCount = 0

        currentGrid.indices.forEach { y ->
            currentGrid[y].indices.forEach { x ->
                if (currentGrid[y][x] && countNeighbors(currentGrid, x, y) < 4) {
                    count++
                    if (partTwo) roundCount++
                    nextGrid[y][x] = false
                }
            }
        }

        currentGrid = nextGrid
        nextGrid = currentGrid.deepToMutableList()
    }

    return count
}

fun countNeighbors(grid: List<List<Boolean>>, x: Int, y: Int): Int {
    var count = 0

    if (y > 0) {
        count += if (x > 0 && grid[y - 1][x - 1]) 1 else 0
        count += if (grid[y - 1][x]) 1 else 0
        count += if (x < grid[0].size - 1 && grid[y - 1][x + 1]) 1 else 0
    }

    count += if (x > 0 && grid[y][x - 1]) 1 else 0
    count += if (x < grid[0].size - 1 && grid[y][x + 1]) 1 else 0

    if (y < grid.size - 1) {
        count += if (x > 0 && grid[y + 1][x - 1]) 1 else 0
        count += if (grid[y + 1][x]) 1 else 0
        count += if (x < grid[0].size - 1 && grid[y + 1][x + 1]) 1 else 0
    }

    return count
}