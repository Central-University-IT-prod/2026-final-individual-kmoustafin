package com.teils.feature.order.form.presentation.screens.orderform.logic

import com.teils.core.mvi.presentation.MviEffect

internal sealed interface OrderFormScreenEffect : MviEffect {
    object NavigateBack : OrderFormScreenEffect
    data class NavigateToOrderPreviewScreen(val orderId: Long) : OrderFormScreenEffect
}