package ru.redbyte.krdcompose.games.nonogram

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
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

    fun exitToMenu() {
        _screenState.value = ScreenState.MENU
    }
}