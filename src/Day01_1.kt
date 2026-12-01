import java.io.File
import java.util.PriorityQueue

fun readInput(name: String) = File("src", "$name.txt").readLines()


class ItemFreq(val key: Int, val freq: Int)

private fun findFrequentId(ids: IntArray): List<Int> {
    val freqMap = hashMapOf<Int, Int>()
    val minHeap = PriorityQueue<ItemFreq>() { i, j -> (i.freq - j.freq) }
    for (i in ids) {
        freqMap[i] = freqMap.getOrDefault(i, 0) + 1
    }
    for ((k,v) in freqMap) {
        if (minHeap.size >= 3) {
            val curr = minHeap.peek()
            if (curr.freq < v) {
                minHeap.poll()
                minHeap.offer(ItemFreq(k, v))
            }
        } else {
            minHeap.offer(ItemFreq(k, v))
        }
    }

    val list = ArrayList<Int>()
    //print(minHeap.size)
    repeat(minHeap.size) {
        val curr = minHeap.poll()
        list.add(curr.key)
    }
    return list
}

private fun idsProduct(ids: IntArray): Long {
    val n = ids.size
    if (n < 1) return -1L
    if (n == 1) return ids[0] * 1L
    if (n == 2) return ids[0] * ids[1] * 1L
    val fi = findFrequentId(ids)
    val result = fi.fold(1L) {acc, x -> acc * x}
    return result
}


fun main() {
    val a = readInput("Day01").map { it.toInt() }.toIntArray()
    print(idsProduct(a))
}