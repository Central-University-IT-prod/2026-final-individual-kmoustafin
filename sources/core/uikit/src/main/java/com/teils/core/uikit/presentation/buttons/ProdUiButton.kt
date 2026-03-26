package com.teils.core.uikit.presentation.buttons

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.teils.core.uikit.presentation.text.ProdUiText

/**
 * # ProdButton
 *
 * Компонент кнопки в стиле ProdUi
 *
 * @param text текст кнопки
 * @param onClick обработчик нажатия
 * @param modifier модификатор Compose
 * @param containerColor цвет фона кнопки
 * @param contentColor цвет текста и иконок кнопки
 * @param enabled активна ли кнопка
 */
@Composable
fun ProdUiButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: ProdUiButtonSize = ProdUiButtonSize.Default,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
    textStyle: TextStyle = MaterialTheme.typography.bodyMedium,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        contentPadding = size.contentPadding,
        shape = RoundedCornerShape(size.cornerRadius),
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            disabledContainerColor = containerColor.copy(alpha = 0.4f),
        ),
    ) {
        ProdUiText(
            text = text,
            style = textStyle,
            color = contentColor.copy(if (enabled) 1f else 0.6f),
        )
    }
}