package ru.redbyte.krdcompose.games.nonogram

import ru.redbyte.krdcompose.games.nonogram.model.CellState
import ru.redbyte.krdcompose.games.nonogram.model.Difficulty
import ru.redbyte.krdcompose.games.nonogram.model.GameState
import ru.redbyte.krdcompose.games.nonogram.model.Nonogram

fun createSampleNonogram(difficulty: Difficulty): Nonogram {
    return when (difficulty) {
        Difficulty.EASY -> create3x3Nonogram()
        Difficulty.NORMAL -> create5x5Nonogram()
        Difficulty.HARD -> create7x7Nonogram()
    }
}

/**
 * Простая нонограмма 3x3 (для обучения)
 * Форма: крестик
 */
private fun create3x3Nonogram(): Nonogram {
    val solution = listOf(
        listOf(true, false, true),
        listOf(false, true, false),
        listOf(true, false, true)
    )

    return Nonogram(
        id = 1,
        title = "Крестик 3x3",
        solution = solution,
        rowHints = calculateRowHints(solution),
        colHints = calculateColHints(solution),
        difficulty = Difficulty.EASY
    )
}

/**
 * Нонограмма 5x5 - форма "Бабочка"
 */
private fun create5x5Nonogram(): Nonogram {
    val solution = listOf(
        listOf(true, true, true, false, false),
        listOf(false, true, false, true, false),
        listOf(true, true, false, true, true),
        listOf(false, true, true, true, false),
        listOf(true, false, true, false, true)
    )

    return Nonogram(
        id = 2,
        title = "Бабочка",
        solution = solution,
        rowHints = calculateRowHints(solution),
        colHints = calculateColHints(solution),
        difficulty = Difficulty.EASY
    )
}

/**
 * Более сложная нонограмма 7x7
 */
private fun create7x7Nonogram(): Nonogram {
    val solution = listOf(
        listOf(true, true, true, true, true, true, true),
        listOf(true, false, false, false, false, false, true),
        listOf(true, false, true, true, true, false, true),
        listOf(true, false, true, false, true, false, true),
        listOf(true, false, true, true, true, false, true),
        listOf(true, false, false, false, false, false, true),
        listOf(true, true, true, true, true, true, true)
    )

    return Nonogram(
        id = 4,
        title = "Рамка 7x7",
        solution = solution,
        rowHints = calculateRowHints(solution),
        colHints = calculateColHints(solution),
        difficulty = Difficulty.HARD
    )
}

private fun calculateRowHints(grid: List<List<Boolean>>): List<List<Int>> {
    return grid.map { row ->
        calculateHints(row)
    }
}

private fun calculateColHints(grid: List<List<Boolean>>): List<List<Int>> {
    return List(grid.size) { j ->
        calculateHints(List(grid.size) { i -> grid[i][j] })
    }
}

private fun calculateHints(line: List<Boolean>): List<Int> {
    val hints = mutableListOf<Int>()
    var count = 0

    for (cell in line) {
        if (cell) {
            count++
        } else if (count > 0) {
            hints.add(count)
            count = 0
        }
    }
    if (count > 0) {
        hints.add(count)
    }

    return if (hints.isEmpty())
        listOf(0)
    else hints
}

fun createInitialGameState(difficulty: Difficulty): GameState {
    val nonogram = createSampleNonogram(difficulty)
    val emptyGrid = List(nonogram.size) {
        MutableList(nonogram.size) { CellState.EMPTY }
    }

    return GameState(
        nonogram = nonogram,
        userGrid = emptyGrid
    )
}