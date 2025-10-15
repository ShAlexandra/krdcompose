package ru.redbyte.krdcompose.games.nonogram.model

data class Nonogram(
    val id: Int,
    val title: String,
    val solution: List<List<Boolean>>,
    val rowHints: List<List<Int>>,
    val colHints: List<List<Int>>,
    val difficulty: Difficulty
) {
    val size: Int
        get() = solution.size
}
