package com.teils.feature.order.form.presentation.screens.orderform.logic

import com.teils.core.mvi.presentation.MviReducer
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldValue
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenEvent
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenEvent as Event
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState as State

internal class OrderFormScreenReducer : MviReducer<State, Event> {

    override fun reduce(state: State, event: OrderFormScreenEvent): State = when (event) {
        is Event.SetLoanInfo -> state.copy(
            loan = event.loan,
            loanDurationYears = event.loan.maximumDurationYears ?: 0,
            loanAmount = ProdUiTextFieldValue()
        )

        is Event.ShowUncompletedFieldsError -> state.copy(showUncompletedFieldsError = true)


        // Passport info tab
        is Event.PassportInfoTab.FullName -> state.copy(fullName = event.value)
        is Event.PassportInfoTab.FirstName -> state.copy(firstName = event.value)
        is Event.PassportInfoTab.SecondName -> state.copy(secondName = event.value)
        is Event.PassportInfoTab.Patronymic -> state.copy(patronymicName = event.value)
        is Event.PassportInfoTab.PassportSeries -> state.copy(passportSeries = event.value)
        is Event.PassportInfoTab.PassportNumber -> state.copy(passportNumber = event.value)
        is Event.PassportInfoTab.PassportIssuedBy -> state.copy(passportIssuedBy = event.value)
        is Event.PassportInfoTab.PassportDivisionCode ->
            state.copy(passportDivisionCode = event.value)

        is Event.PassportInfoTab.PassportIssueDate -> state.copy(passportIssueDate = event.value)
        is Event.PassportInfoTab.RegistrationAddress ->
            state.copy(registrationAddress = event.value)

        is Event.PassportInfoTab.INN -> state.copy(inn = event.value)
        is Event.PassportInfoTab.SNILS -> state.copy(snils = event.value)


        // Personal info tab
        is Event.PersonalInfoTab.Email -> state.copy(email = event.value)
        is Event.PersonalInfoTab.PhoneNumber -> state.copy(phoneNumber = event.value)
        is Event.PersonalInfoTab.PostalCode -> state.copy(postalCode = event.value)
        is Event.PersonalInfoTab.EmployerName -> state.copy(employerName = event.value)
        is Event.PersonalInfoTab.EmployerINN -> state.copy(employerINN = event.value)
        is Event.PersonalInfoTab.MonthlyIncome -> state.copy(monthlyIncome = event.value)
        is Event.PersonalInfoTab.MonthlyIncomeCurrency ->
            state.copy(monthlyIncomeCurrency = event.newValue)


        // Loan info tab
        is Event.LoanInfoTab.LoanAmount -> state.copy(loanAmount = event.value)
        is Event.LoanInfoTab.LoanAmountCurrency -> state.copy(
            loanAmount = event.loanAmountValue,
            loanAmountCurrency = event.loanAmountCurrency,
        )

        is Event.LoanInfoTab.LoanDurationYears -> state.copy(loanDurationYears = event.value)
        is Event.LoanInfoTab.ObjectToBuy -> state.copy(objectToBuy = event.value)
        is Event.LoanInfoTab.VehicleToBuy -> state.copy(vehicleToBuy = event.value)
        is Event.LoanInfoTab.LeasingGoal -> state.copy(leasingGoal = event.value)
    }
}