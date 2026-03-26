package com.teils.feature.order.form.presentation.screens.orderform.logic

import com.teils.common.loans.utils.loan.LoanType
import com.teils.core.mvi.presentation.MviCommand
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldValue

internal sealed interface OrderFormScreenCommand : MviCommand {

    data class SetLoanType(val loanType: LoanType) : OrderFormScreenCommand
    data object BackButtonClick : OrderFormScreenCommand
    data object ContinueButtonClick : OrderFormScreenCommand

    sealed interface PassportInfoTab : OrderFormScreenCommand {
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

    sealed interface PersonalInfoTab : OrderFormScreenCommand {
        data class Email(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class PhoneNumber(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class PostalCode(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class EmployerName(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class EmployerINN(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data class MonthlyIncome(val value: ProdUiTextFieldValue) : PersonalInfoTab
        data object MonthlyIncomeChangeCurrency : PersonalInfoTab
    }

    sealed interface LoanInfoTab : OrderFormScreenCommand {
        data class LoanAmount(val value: ProdUiTextFieldValue) : LoanInfoTab
        data object LoanAmountChangeCurrency : LoanInfoTab
        data class LoanDurationYears(val value: Int) : LoanInfoTab
        data class ObjectToBuy(val value: ProdUiTextFieldValue) : LoanInfoTab
        data class VehicleToBuy(val value: ProdUiTextFieldValue) : LoanInfoTab
        data class LeasingGoal(val value: ProdUiTextFieldValue) : LoanInfoTab
    }
}