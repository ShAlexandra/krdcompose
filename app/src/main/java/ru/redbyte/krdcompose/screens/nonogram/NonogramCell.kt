package ru.redbyte.krdcompose.screens.nonogram

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.redbyte.krdcompose.games.nonogram.model.CellState

@Composable
fun NonogramCell(
    state: CellState,
    onClick:()-> Unit,
    onLongClick:()-> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (state) {
        CellState.EMPTY -> Color.White
        CellState.FILLED -> Color.Black
        CellState.CROSSED -> Color.White
    }

    val borderColor = if (state == CellState.FILLED) Color.White else Color.Black

    Box(
        modifier = modifier
            .background(backgroundColor)
            .border(1.dp, borderColor)
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            )
    ) {
        // Если клетка отмечена крестиком, рисуем красный крестик
        if (state == CellState.CROSSED) {
            CrossIcon()
        }
    }
}

@Composable
fun CrossIcon() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val strokeWidth = 3f
        val padding = size.width * 0.2f

        // Диагональная линия слева-направо
        drawLine(
            color = Color.Red,
            start = Offset(padding, padding),
            end = Offset(size.width - padding, size.height - padding),
            strokeWidth = strokeWidth
        )

        // Диагональная линия справа-налево
        drawLine(
            color = Color.Red,
            start = Offset(size.width - padding, padding),
            end = Offset(padding, size.height - padding),
            strokeWidth = strokeWidth
        )
    }
}