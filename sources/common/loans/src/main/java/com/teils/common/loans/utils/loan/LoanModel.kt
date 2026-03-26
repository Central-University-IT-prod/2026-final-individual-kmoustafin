package com.teils.common.loans.utils.loan

import androidx.annotation.DrawableRes
import com.teils.core.money.utils.money.MoneyAmount

/**
 * # LoanModel
 *
 * Модель данных с информацией о кредите.
 *
 * @param type тип кредита (потребительский, ипотека и тд)
 * @param name название кредита
 * @param maximumAmount максимальная сумма кредита в валюте
 * @param maximumDurationYears максимальная длительность кредита в годах
 * @param interestRate процентная ставка
 * @param paymentType тип платежа (аннуитетный/дифференцированный)
 * @param colorHex цвет для ui
 * @param imageRes картинка для ui
 */
data class LoanModel(
    val type: LoanType,
    val name: String,
    val maximumAmount: MoneyAmount? = null,
    val maximumDurationYears: Int? = null,
    val interestRate: Float,
    val paymentType: PaymentType,
    val colorHex: String,
    @get:DrawableRes val imageRes: Int,
)