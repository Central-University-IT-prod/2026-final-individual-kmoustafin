package com.teils.common.loans.data.mapper

import androidx.annotation.DrawableRes
import com.teils.common.loans.data.source.assets.loans.dto.LoansAssetDto
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.loans.utils.loan.PaymentType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount

internal fun LoansAssetDto.mapToLoanModel(name: String, @DrawableRes imageResource: Int) =
    LoanModel(
        type = LoanType.valueOf(type),
        name = name,
        maximumAmount = maximumAmountRub?.let { MoneyAmount(Currency.RUB, it.toBigDecimal()) },
        maximumDurationYears = maximumDurationYears,
        interestRate = interestRate,
        paymentType = PaymentType.valueOf(paymentType),
        colorHex = colorHex,
        imageRes = imageResource,
    )