package com.teils.core.uikit.presentation.buttons

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * # ProdUiButtonSize
 *
 * Размер кнопки из ProdUi
 */
sealed class ProdUiButtonSize(val contentPadding: PaddingValues, val cornerRadius: Dp) {

    object Small : ProdUiButtonSize(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 2.dp),
        cornerRadius = 16.dp,
    )

    object Default : ProdUiButtonSize(
        contentPadding = PaddingValues(16.dp),
        cornerRadius = 20.dp,
    )
}