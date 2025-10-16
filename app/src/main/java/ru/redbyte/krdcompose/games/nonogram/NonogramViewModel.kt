package ru.redbyte.krdcompose.games.nonogram

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ru.redbyte.krdcompose.games.nonogram.model.CellState
import ru.redbyte.krdcompose.games.nonogram.model.Difficulty
import ru.redbyte.krdcompose.games.nonogram.model.GameState
import ru.redbyte.krdcompose.games.nonogram.model.ScreenState

class NonogramViewModel : ViewModel() {

    private val _screenState = mutableStateOf(ScreenState.MENU)
    val screenState: State<ScreenState> = _screenState

    private val _gameState = MutableStateFlow<GameState?>(null)
    val gameState: StateFlow<GameState?> = _gameState

    var currentDifficulty: Difficulty = Difficulty.EASY
        private set


    fun startGame(difficulty: Difficulty) {

        currentDifficulty = difficulty

        _screenState.value = ScreenState.GAME
        _gameState.value = createInitialGameState(difficulty)

    }

    fun updateCell(row: Int, col: Int, isLongPress: Boolean = false) {
        val currentState = _gameState.value ?: return
        val newGrid = currentState.userGrid.map { it.toMutableList() }
        val currentCellState = newGrid[row][col]

        newGrid[row][col] = when {
            isLongPress -> {
//                долгое нажатие: EMPTY <-> CROSSED, FILLED -> CROSSED
                when (currentCellState) {
                    CellState.EMPTY -> CellState.CROSSED
                    CellState.CROSSED -> CellState.EMPTY
                    CellState.FILLED -> CellState.CROSSED
                }
            }

            else -> {
                when (currentCellState) {
                    CellState.EMPTY -> CellState.FILLED
                    CellState.CROSSED -> CellState.FILLED
                    CellState.FILLED -> CellState.EMPTY
                }
            }
        }

//        Проверка, не совершил ли игрок ошибки
        val mistakeMade = checkForMistake(newGrid, currentState.nonogram.solution, row, col)
        //TODO и вычитать ошибки при их исправлениях
        val newMistakes = if (mistakeMade) currentState.mistakes + 1 else currentState.mistakes

        _gameState.value = currentState.copy(
            userGrid = newGrid,
            mistakes = newMistakes,
            isComplited = checkSolution(newGrid, currentState.nonogram.solution)
        )
    }

    private fun checkForMistake(
        userGrid: List<List<CellState>>,
        solution: List<List<Boolean>>,
        row: Int,
        col: Int
    ): Boolean {
        val userCell = userGrid[row][col]
        val solutionCell = solution[row][col]

        return userCell == CellState.FILLED && !solutionCell
    }

    private fun checkSolution(
        userGrid: List<List<CellState>>,
        solution: List<List<Boolean>>
    ): Boolean {
        for (i in solution.indices) {
            for(j in solution[i].indices) {
                val userCell = userGrid[i][j]
                val solutionCell = solution[i][j]

                if (solutionCell && userCell != CellState.FILLED){
                    return false
                }

                if (!solutionCell && userCell == CellState.FILLED) {
                    return false
                }
            }
        }
        return true
    }

    fun exitToMenu() {
        _screenState.value = ScreenState.MENU
    }
}