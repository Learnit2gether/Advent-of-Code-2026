val map = hashMapOf<Char, Int>().apply {
    put('r', 0)
    put('o', 1)
    put('y', 2)
    put('g', 3)
    put('b',4)
    put('v',5)
}

fun findDistance(instruction: String): Int {
    val map = hashMapOf<Char, Int>()
    map['r'] = 0
    map['o'] = 1
    map['y'] = 2
    map['g'] = 3
    map['b'] = 4
    map['v'] = 5
    var prev = 'r'
    var dist = 0
    for ( curr in instruction.toCharArray()) {
        val cw = map.get(curr) ?: 0
        val pw = map.get(prev) ?: 0
        val step = if (cw > pw) {
            cw - pw
        } else {
            (6 - pw) + cw
        }
        dist += step
        prev = curr
    }
    return dist
}


fun main() {
    val input = readInput("Day02")[0]
    print(findDistance(input))
}