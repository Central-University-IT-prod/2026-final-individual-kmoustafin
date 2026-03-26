package com.teils.feature.order.form.presentation.screens.orderform.logic

import com.teils.common.loans.utils.loan.LoanModel
import com.teils.core.money.utils.currency.Currency
import com.teils.core.mvi.presentation.MviEvent
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldValue

internal sealed interface OrderFormScreenEvent : MviEvent {

    data class SetLoanInfo(val loan: LoanModel) : OrderFormScreenEvent
    data object ShowUncompletedFieldsError : OrderFormScreenEvent

    sealed interface PassportInfoTab : OrderFormScreenEvent {
        data class FullName(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class FirstName(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class SecondName(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class Patronymic(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class PassportSeries(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class PassportNumber(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class PassportIssuedBy(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class PassportDivisionCode(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class PassportIssueDate(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class RegistrationAddress(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class INN(val value: ProdUiTextFieldValue) : PassportInfoTab
        data class SNILS(val value: ProdUiTextFieldValue) : PassportInfoTab
    }

    sealed interface PersonalInfoTab : OrderFormScreenEvent {
        data class Email(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class PhoneNumber(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class PostalCode(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class EmployerName(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class EmployerINN(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class MonthlyIncome(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class MonthlyIncomeCurrency(val newValue: Currency) : PersonalInfoTab
    }

    sealed interface LoanInfoTab : OrderFormScreenEvent {
        data class LoanAmount(val value: ProdUiTextFieldValue) : LoanInfoTab
        data class LoanAmountCurrency(
            val loanAmountValue: ProdUiTextFieldValue,
            val loanAmountCurrency: Currency,
        ) : LoanInfoTab

        data class LoanDurationYears(val value: Int) : LoanInfoTab
        data class ObjectToBuy(val value: ProdUiTextFieldValue) : LoanInfoTab
        data class VehicleToBuy(val value: ProdUiTextFieldValue) : LoanInfoTab
        data class LeasingGoal(val value: ProdUiTextFieldValue) : LoanInfoTab
    }
}