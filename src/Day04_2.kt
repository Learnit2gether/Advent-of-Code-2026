private fun findPeriod(sample: String): Int {
    val n = sample.length
    var p = 1
    while (p < n) {
        val temp = sample.toCharArray()
        var match = true
        for ( i in 0 until n) {
            val j = i % p
            if (temp[i] != temp[j]) {
                when {
                    temp[i] == '?' -> continue
                    temp[j] == '?' -> {
                        temp[j] = temp[i]
                        continue
                    }
                    else -> {
                        match = false
                        break
                    }
                }
            }
        }
        if (match) break
        p++
    }

    return sample.take(p).length
}

fun main() {
    val input = readInput("Day04").joinToString("")
    println(findPeriod(input))

}