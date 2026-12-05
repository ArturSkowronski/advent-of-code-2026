fun main() {
    fun period(barcode: String): Long = (1..barcode.length).first { period ->
        val colors = CharArray(period) { '?' }
        barcode.indices.all { i ->
            val color = barcode[i]
            val seen = colors[i % period]
            when {
                color == '?' -> true
                seen == '?' -> true.also { colors[i % period] = color }
                else -> seen == color
            }
        }
    }.toLong()

    fun part1(input: List<String>): Long = input
        .filter { it.isNotBlank() }
        .sumOf { period(it) }

    fun part2(input: List<String>): Long = period(input.joinToString("") { it.trim() })

    val testInput = readInput("Day04_test")
    check(part1(testInput) == 16L)
    check(part2("rro??\n?g\n?g???\n??r?????\n??g?\n??\nyy?v?o\n???v\nb?g??\n?y??v?or\n????r?o\n??\n?????\n?r??v?r".lines()) == 16L)

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
