package com.teils.common.ai.presentation.views.aiwidget

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.teils.common.ai.utils.aiwidget.AiWidgetMode

/**
 * #  AiWidget
 *
 * Виджет с встроенным ИИ агентом
 *
 * @param mode режим работы модели (анализ ключевой ставки и тп)
 * @param modifier модификатор Compose
 */
@Composable
fun AiWidget(mode: AiWidgetMode, modifier: Modifier = Modifier) {
    AiWidgetView(mode, modifier)
}