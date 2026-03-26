package com.teils.feature.order.form.presentation.screens.orderform.logic.state

import com.teils.common.loans.utils.loan.LoanModel
import com.teils.core.money.utils.currency.Currency
import com.teils.core.mvi.presentation.MviState
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldValue

internal data class OrderFormScreenState(
    val loan: LoanModel? = null,
    val showUncompletedFieldsError: Boolean = false,
    val fullName: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val firstName: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val secondName: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val patronymicName: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val passportSeries: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val passportNumber: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val passportIssuedBy: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val passportDivisionCode: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val passportIssueDate: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val registrationAddress: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val inn: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val snils: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val email: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val phoneNumber: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val postalCode: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val employerName: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val employerINN: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val monthlyIncome: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val monthlyIncomeCurrency: Currency = Currency.RUB,
    val loanAmount: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val loanAmountCurrency: Currency = Currency.RUB,
    val loanDurationYears: Int = 1,
    val objectToBuy: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val vehicleToBuy: ProdUiTextFieldValue = ProdUiTextFieldValue(),
    val leasingGoal: ProdUiTextFieldValue = ProdUiTextFieldValue(),
) : MviState