package com.teils.core.uikit.presentation.text

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/**
 * # ProdUiText
 *
 * Компонент текста в стиле ProdUi.
 *
 * @param text текст для отображения
 * @param modifier модификатор Compose
 * @param color цвет текста
 * @param style стиль текста
 * @param textAlign выравнивание текста
 * @param maxLines видимое количество строк, при переполнении нижняя строка частично перекрывается градиентом.
 * @param overflowFadeColor цвет градиента, который появляется снизу при превышении [maxLines]
 */
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ProdUiText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onBackground,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    textAlign: TextAlign = TextAlign.Start,
    maxLines: Int = Int.MAX_VALUE,
    overflowEnabled: Boolean = false,
    overflowFadeColor: Color = MaterialTheme.colorScheme.surface
) {
    val isOverflowing = remember { mutableStateOf(false) }

    val fadeHeight by animateDpAsState(
        if (isOverflowing.value) 32.dp else 0.dp
    )

    Box(modifier) {
        Text(
            text = text,
            color = color,
            style = style,
            textAlign = textAlign,
            maxLines = maxLines,
            overflow = if (overflowEnabled) TextOverflow.Clip else TextOverflow.Ellipsis,
            onTextLayout = { textLayoutResult ->
                isOverflowing.value = textLayoutResult.hasVisualOverflow
            },
        )

        if (overflowEnabled) {
            Spacer(
                Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(fadeHeight)
                    .background(
                        brush = Brush.verticalGradient(
                            listOf(
                                Color.Transparent,
                                overflowFadeColor
                            )
                        )
                    )
            )
        }
    }
}