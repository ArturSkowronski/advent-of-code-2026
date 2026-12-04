fun main() {
    fun trees(input: List<String>) = input
        .flatMapIndexed { r, line -> line.indices.filter { line[it] == '#' }.map { Pair(r, it) } }
        .toSet()

    fun part1(input: List<String>): Long {
        val trees = trees(input)
        return trees
            .flatMap { p -> trees.filter { it.first == p.first && it.second > p.second }.map { Pair(p, it) } }
            .count { (p, q) ->
                val d = q.second - p.second
                Pair(p.first + d, p.second) in trees && Pair(q.first + d, q.second) in trees
            }
            .toLong()
    }

    fun part2(input: List<String>): Long {
        val trees = trees(input)
        return trees
            .flatMap { p -> trees.filter { it != p }.map { Pair(p, it) } }
            .count { (p, q) ->
                val dr = q.second - p.second
                val dc = p.first - q.first
                Pair(p.first + dr, p.second + dc) in trees && Pair(q.first + dr, q.second + dc) in trees
            }
            .toLong() / 4
    }

    val testInput = readInput("Day03_test")
    check(part1(testInput) == 5L)
    check(part1(List(5) { "#####" }) == 30L)
    check(part2(List(7) { "#######" }) == 196L)

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
