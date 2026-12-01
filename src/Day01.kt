fun main() {
    fun part1(input: List<String>): Int {
        val groupBy = input
            .map { it.toInt() }
            .groupBy { it }
            .map{Pair(it.key, it.value.size)}
            .sortedBy { it.second }
            .reversed()
            .take(3)
            .map { it.first }
            .toList()
        return groupBy.reduce { pair, acc -> (pair * acc) }
    }

    fun part2(input: List<String>): Int {
        val groupBy = input
            .map { it.toInt() }
            .groupBy { it }
            .map{Pair(it.key, it.value.size)}
            .sortedBy { it.second }
            .take(3)
            .map { it.first }
            .toList()
        return groupBy.reduce { pair, acc -> (pair * acc) }
    }

    // Test if implementation meets criteria from the description, like:
    check(part1(listOf("1")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
