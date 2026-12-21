private fun buildLps(sample: String): String {
    val n = sample.length
    //println(sample)
    val lps = IntArray(n) { 0 }
    var i = 0
    var j = 1
    while (j < n) {
        if (sample[j] == sample[i]) {
            i++
            lps[j] = i
            j++
        } else {
            if (i > 0) {
                i = lps[i - 1]
            } else {
                j++
            }
        }
    }
    // subtracting overlapping part to find periodic period P
    val p = n - lps[n-1]
    return sample.take(p)
}

private fun findP(sample: String, sampleSet: Set<Char>): Int {
    val i = sample.indexOf('?')
    //println(sample)
    if (i == -1) {
        val lps = buildLps(sample).length
        //println("$sample $lps")
        return lps
    }
    var min = sample.length
    for ( x in sampleSet) {
        //println(x)
        if (x == '?') continue
        val ns = sample.toCharArray()
        ns[i] = x
        min = minOf(min, findP(String(ns), sampleSet))
    }
    return min
}

private fun findRepeat(sample: String): Int {
    // scan sample for unique chars
    val charset = sample.toSet()
    if (charset.size == 1 && charset.contains('?')) return 1
    if (charset.size == 2 && charset.contains('?')) return 1
    return findP(sample, charset)
}

fun main() {
    val input = readInput("Day04")
    var sum = 0
    for ( sample in input) {
        val repeat = findRepeat(sample)
        sum += repeat
        //println("${sample} ${repeat}")
    }
    println("Sum $sum")
}