private fun rearrange(instruction: String): String {
    val list = ArrayList<Pair<Char,Int>>()
    for (curr in instruction.toCharArray()) {
        list.add(Pair(curr, map.getOrDefault(curr,0)))
    }
    list.sortByDescending { it.second }
    var transformed = String(list.map { it.first }.toCharArray())
    val rindex = transformed.indexOf('r')
    if (rindex == -1) return transformed
    transformed = transformed.substring(rindex) + transformed.take(rindex)
    return transformed
}

fun findFurthestDistance(instruction: String): Int {
    val transformedInput = rearrange(instruction)
    return findDistance(transformedInput)
}

fun main() {
    val input = readInput("Day02")[0]
    print(findFurthestDistance(input))
}