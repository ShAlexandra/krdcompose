package ru.redbyte.krdcompose.games.nonogram

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import ru.redbyte.krdcompose.games.nonogram.model.Difficulty
import ru.redbyte.krdcompose.games.nonogram.model.ScreenState

class NonogramViewModel : ViewModel() {

    private val _screenState = mutableStateOf(ScreenState.MENU)
    val screenState: State<ScreenState> = _screenState

    var currentDifficulty: Difficulty = Difficulty.EASY
        private set


    fun startGame(difficulty: Difficulty) {

        currentDifficulty = difficulty

        _screenState.value = ScreenState.GAME
    }

    fun exitToMenu() {
        _screenState.value = ScreenState.MENU
    }
}