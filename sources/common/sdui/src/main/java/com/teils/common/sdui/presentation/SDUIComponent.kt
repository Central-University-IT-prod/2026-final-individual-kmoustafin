package com.teils.common.sdui.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * # SDUIComponent
 *
 * Вью, отрисовывающий UI, получаемый с сервера. Компонент использует библиотеку
 * [DivKit](https://divkit.tech/)
 *
 * @param componentId идентификатор(название файла .json из
 * [репозитория](https://github.com/T-e-i-l-s/mocks). Например, base_card
 * @param shimmer Composable-блок, отоброжаемый при загрузке
 * @param modifier модификатор Compose
 */
@Composable
fun SDUIComponent(
    componentId: String,
    shimmer: @Composable () -> Unit,
    modifier: Modifier,
) {
    SDUIComponentView(componentId, shimmer, modifier)
}