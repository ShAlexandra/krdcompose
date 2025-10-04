package ru.redbyte.krdcompose.screens.nonogram

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.redbyte.krdcompose.games.nonogram.model.ScreenState
import ru.redbyte.krdcompose.games.nonogram.NonogramViewModel

@Composable
fun NonogramApp(viewModel: NonogramViewModel = viewModel()) {
    val screenState by viewModel.screenState
    when (screenState) {
        ScreenState.MENU -> DifficultyScreen(
            onStartGame = { diff ->
                viewModel.startGame(diff)
            }
        )

        ScreenState.GAME -> NonogramGameScreen(viewModel)
    }
}