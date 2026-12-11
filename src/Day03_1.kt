import kotlin.math.min

private fun squareCount(grid: Array<CharArray>): Int {
    val m = grid.size
    var count = 0
    for ( i in 0 until m) {
        for ( j in 0 until m) {
            if (grid[i][j] == '#') {
                for ( level in 1 until min(m-i, m-j))
                if (grid[i + level][j] == '#' && grid[i + level][j + level] == '#' && grid[i][j + level] == '#') { count++ }
            }
        }
    }
    return count
}

fun main() {
    val input: Array<CharArray> = readInput("Day03").map { it.toCharArray() }.toTypedArray()
    print("count is ${squareCount(input)}")
}