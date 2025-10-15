package ru.redbyte.krdcompose.games.nonogram.model

data class GameState(
    val nonogram: Nonogram,
    val userGrid: List<MutableList<CellState>>,
    val isComplited: Boolean = true,
    val mistakes: Int = 0
) {
    val size: Int
        get() = nonogram.size

    fun isValid(): Boolean {
        for (i in 0 until size-1) {
            for (j in 0 until size) {
                val userCell = userGrid[i][j]
                val solutionCell = nonogram.solution[i][j]

                if (userCell == CellState.FILLED && !solutionCell) {
                    return false
                }
            }
        }
        return true
    }
}
