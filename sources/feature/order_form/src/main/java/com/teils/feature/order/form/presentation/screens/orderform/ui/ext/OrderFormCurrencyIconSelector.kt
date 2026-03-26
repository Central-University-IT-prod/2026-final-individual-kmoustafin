package com.teils.feature.order.form.presentation.screens.orderform.ui.ext

import androidx.annotation.DrawableRes
import com.teils.core.money.utils.currency.Currency
import com.teils.feature.order.form.R

@get:DrawableRes
internal val Currency.icon: Int
    get() = when (this) {
        Currency.RUB -> R.drawable.currency_rub
        Currency.USD -> R.drawable.currency_usd
        Currency.EUR -> R.drawable.currency_eur
        Currency.CNY -> R.drawable.currency_cny
        Currency.USDT -> R.drawable.currency_usdt
    }