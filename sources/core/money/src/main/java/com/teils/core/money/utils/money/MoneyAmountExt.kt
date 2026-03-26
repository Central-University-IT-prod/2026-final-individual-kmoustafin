package com.teils.core.money.utils.money

import java.math.BigDecimal
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

/**
 * Расширение, которое приводит объект [MoneyAmount] к строке формата **1 000 000,2 $**
 */
fun MoneyAmount.toFormattedString(): String {
    return "${this.value.toFormattedString()}\u00A0${this.currency.symbol}"
}

/**
 * Расширение, которое приводит [BigDecimal] к строке формата **1 000 000,2**
 */
fun BigDecimal.toFormattedString(): String {
    val symbols = DecimalFormatSymbols(Locale.getDefault()).apply {
        groupingSeparator = '\u00A0'
        decimalSeparator = ','
    }
    val formatter = DecimalFormat("#,##0.##", symbols)
    return formatter.format(this)
}