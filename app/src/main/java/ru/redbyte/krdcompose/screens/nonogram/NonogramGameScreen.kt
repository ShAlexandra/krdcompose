package ru.redbyte.krdcompose.screens.nonogram

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import ru.redbyte.krdcompose.games.nonogram.NonogramViewModel

@Composable
fun NonogramGameScreen(viewModel: NonogramViewModel) {

    Surface {
        Box{
            Text(text = viewModel.currentDifficulty.toString())
        }
    }
}