import kotlin.math.min

private fun rotateSquareCount(grid: Array<CharArray>): Int {
    val m = grid.size
    val n = grid[0].size
    var count = 0
    for ( i in 0 until m) {
        for ( j in 0 until n) {
            if (grid[i][j] == '#') {
                for ( p in 0 until min(m-i, n-j))
                    for (q in 1 until min(i+1, m-j-p)){
                        // topic - vector algebra
                        if (grid[i + p][j + q] == '#' && grid[i - q][j + p] == '#' && grid[i + p - q][j + q + p] == '#') { count++ }
                    }
            }
        }
    }
    return count
}

fun main() {
    val input: Array<CharArray> = readInput("Day03").map { it.toCharArray() }.toTypedArray()
    print("count is ${rotateSquareCount(input)}")
}