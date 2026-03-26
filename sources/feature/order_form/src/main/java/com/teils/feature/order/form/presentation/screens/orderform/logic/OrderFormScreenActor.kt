@file:Suppress("MaxLinesLimit")

package com.teils.feature.order.form.presentation.screens.orderform.logic

import com.teils.common.loans.domain.repository.LoansRepository
import com.teils.common.orders.domain.repository.OrdersRepository
import com.teils.core.money.utils.currency.Currency
import com.teils.core.mvi.presentation.MviActor
import com.teils.core.mvi.presentation.MviActorResult
import com.teils.core.vibration.presentation.ProdVibrator
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.ext.checkIsOrderFormCompleted
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.ext.toOrderModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenCommand as Command
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenEffect as Effect
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenEvent as Event
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState as State

internal class OrderFormScreenActor @Inject constructor(
    private val loansRepository: LoansRepository,
    private val ordersRepository: OrdersRepository,
    private val prodVibrator: ProdVibrator,
) : MviActor<State, Command, Event, Effect> {

    companion object {
        private const val DATE_FORMAT = "dd.MM.yyyy"
    }

    override suspend fun handleCommand(
        state: State,
        command: Command
    ): MviActorResult<Event, Effect> = when (command) {
        is Command.SetLoanType -> {
            val loan = loansRepository.getLoanByType(command.loanType)
            MviActorResult(events = listOfNotNull(loan?.let { Event.SetLoanInfo(it) }))
        }

        is Command.ContinueButtonClick -> {
            val order = runCatching { state.toOrderModel() }.getOrNull()

            if (!state.checkIsOrderFormCompleted() || order == null) {
                prodVibrator.vibrate(ProdVibratorMode.MEDIUM_VIBRATION)
                MviActorResult(events = listOf(Event.ShowUncompletedFieldsError))
            } else {
                withContext(Dispatchers.IO) {
                    val createdOrderId = ordersRepository.createOrder(order)
                    MviActorResult(
                        effects = listOf(Effect.NavigateToOrderPreviewScreen(createdOrderId))
                    )
                }
            }
        }

        is Command.BackButtonClick -> MviActorResult(effects = listOf(Effect.NavigateBack))


        // Passport info tab
        is Command.PassportInfoTab.FullName ->
            MviActorResult(events = listOf(Event.PassportInfoTab.FullName(command.value)))

        is Command.PassportInfoTab.FirstName ->
            MviActorResult(events = listOf(Event.PassportInfoTab.FirstName(command.value)))

        is Command.PassportInfoTab.SecondName ->
            MviActorResult(events = listOf(Event.PassportInfoTab.SecondName(command.value)))

        is Command.PassportInfoTab.Patronymic ->
            MviActorResult(events = listOf(Event.PassportInfoTab.Patronymic(command.value)))

        is Command.PassportInfoTab.PassportSeries ->
            MviActorResult(events = listOf(Event.PassportInfoTab.PassportSeries(command.value)))

        is Command.PassportInfoTab.PassportNumber ->
            MviActorResult(events = listOf(Event.PassportInfoTab.PassportNumber(command.value)))

        is Command.PassportInfoTab.PassportIssuedBy ->
            MviActorResult(events = listOf(Event.PassportInfoTab.PassportIssuedBy(command.value)))

        is Command.PassportInfoTab.PassportDivisionCode ->
            MviActorResult(
                events = listOf(Event.PassportInfoTab.PassportDivisionCode(command.value))
            )

        is Command.PassportInfoTab.PassportIssueDate -> {
            val valid = runCatching {
                !LocalDate.parse(command.value.text, DateTimeFormatter.ofPattern(DATE_FORMAT))
                    .isAfter(LocalDate.now())
            }.getOrDefault(true)

            MviActorResult(
                events = listOf(
                    Event.PassportInfoTab.PassportIssueDate(
                        command.value.copy(error = !valid || command.value.error)
                    )
                )
            )
        }

        is Command.PassportInfoTab.RegistrationAddress ->
            MviActorResult(
                events = listOf(Event.PassportInfoTab.RegistrationAddress(command.value))
            )

        is Command.PassportInfoTab.INN ->
            MviActorResult(events = listOf(Event.PassportInfoTab.INN(command.value)))

        is Command.PassportInfoTab.SNILS ->
            MviActorResult(events = listOf(Event.PassportInfoTab.SNILS(command.value)))


        // Personal info tab
        is Command.PersonalInfoTab.Email ->
            MviActorResult(events = listOf(Event.PersonalInfoTab.Email(command.value)))

        is Command.PersonalInfoTab.PhoneNumber ->
            MviActorResult(events = listOf(Event.PersonalInfoTab.PhoneNumber(command.value)))

        is Command.PersonalInfoTab.PostalCode ->
            MviActorResult(events = listOf(Event.PersonalInfoTab.PostalCode(command.value)))

        is Command.PersonalInfoTab.EmployerName ->
            MviActorResult(events = listOf(Event.PersonalInfoTab.EmployerName(command.value)))

        is Command.PersonalInfoTab.EmployerINN ->
            MviActorResult(events = listOf(Event.PersonalInfoTab.EmployerINN(command.value)))

        is Command.PersonalInfoTab.MonthlyIncome ->
            MviActorResult(events = listOf(Event.PersonalInfoTab.MonthlyIncome(command.value)))

        is Command.PersonalInfoTab.MonthlyIncomeChangeCurrency -> {
            MviActorResult(
                events = listOf(
                    Event.PersonalInfoTab.MonthlyIncomeCurrency(state.monthlyIncomeCurrency.next)
                )
            )
        }


        // Loan info tab
        is Command.LoanInfoTab.LoanAmount -> {
            val exceedingLimit = runCatching {
                state.loanAmountCurrency == Currency.RUB &&
                        command.value.text.toBigDecimal() > state.loan?.maximumAmount?.value
            }.getOrDefault(false)

            MviActorResult(
                events = listOf(
                    Event.LoanInfoTab.LoanAmount(command.value.copy(error = exceedingLimit))
                )
            )
        }

        is Command.LoanInfoTab.LoanAmountChangeCurrency -> {
            val next = state.loanAmountCurrency.next

            val amountExceedingLimit = runCatching {
                next == Currency.RUB &&
                        state.loanAmount.text.toBigDecimal() > state.loan?.maximumAmount?.value
            }.getOrDefault(false)

            MviActorResult(
                events = listOf(
                    Event.LoanInfoTab.LoanAmountCurrency(
                        loanAmountValue = state.loanAmount.copy(error = amountExceedingLimit),
                        loanAmountCurrency = next,
                    )
                )
            )
        }

        is Command.LoanInfoTab.LoanDurationYears ->
            MviActorResult(events = listOf(Event.LoanInfoTab.LoanDurationYears(command.value)))

        is Command.LoanInfoTab.ObjectToBuy ->
            MviActorResult(events = listOf(Event.LoanInfoTab.ObjectToBuy(command.value)))

        is Command.LoanInfoTab.VehicleToBuy ->
            MviActorResult(events = listOf(Event.LoanInfoTab.VehicleToBuy(command.value)))

        is Command.LoanInfoTab.LeasingGoal ->
            MviActorResult(events = listOf(Event.LoanInfoTab.LeasingGoal(command.value)))
    }

    private val Currency.next: Currency
        get() {
            val allCurrencies = Currency.entries
            val currentIndex = allCurrencies.indexOf(this)
            return allCurrencies[(currentIndex + 1) % allCurrencies.size]
        }
}