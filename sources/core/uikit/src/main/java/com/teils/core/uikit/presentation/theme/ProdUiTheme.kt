package com.teils.core.uikit.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.teils.core.uikit.presentation.theme.configs.DarkColorScheme
import com.teils.core.uikit.presentation.theme.configs.LightColorScheme
import com.teils.core.uikit.presentation.theme.configs.Typography

/**
 * # ProdUiTheme
 *
 * Тема в стиле ProdUi с поддержкой светлой и тёмной схемы
 *
 * ## Шрифты
 * - display(large/medium/small) - крупные заголовки
 * - title(large/medium/small) - стандартные заголовки
 * - body(large/medium/small) - основной текст
 *
 * ## Цвета
 * - background, surface, surfaceVariant - фоновые цвета
 * - onBackground, onSurface, onSurfaceVariant - текст на фоне
 * - primary / onPrimary - основной акцент и текст на нём
 * - secondary / onSecondary - вторичный акцент и текст на нём
 * - error - цвет ошибок
 *
 * @param darkTheme использовать тёмную тему (по умолчанию берётся системная настройка)
 * @param content контент, к которому применяется тема
 */
@Composable
fun ProdUiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        typography = Typography,
        colorScheme = colorScheme,
        content = content
    )
}