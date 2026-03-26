package com.teils.feature.order.form.state

import com.teils.common.loans.utils.loan.LoanModel
import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.loans.utils.loan.PaymentType
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldValue
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.ext.toOrderModel
import org.junit.Test
import java.math.BigDecimal
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class OrderFormScreenStateMapperTest {

    private fun createLoan() = LoanModel(
        type = LoanType.CREDIT_CARD,
        name = "Test Loan",
        maximumAmount = null,
        maximumDurationYears = null,
        interestRate = 10.5f,
        paymentType = PaymentType.ANNUITY,
        colorHex = "#FFFFFF",
        imageRes = 0,
    )

    @Test
    fun toOrderModel_shouldMapAllFieldsCorrectly() {
        // GIVEN
        val state = OrderFormScreenState(
            loan = createLoan(),
            fullName = ProdUiTextFieldValue("John Doe"),
            firstName = ProdUiTextFieldValue("John"),
            secondName = ProdUiTextFieldValue("Middle"),
            patronymicName = ProdUiTextFieldValue("Patro"),
            passportSeries = ProdUiTextFieldValue("AB"),
            passportNumber = ProdUiTextFieldValue("123456"),
            passportIssuedBy = ProdUiTextFieldValue("Gov Office"),
            passportDivisionCode = ProdUiTextFieldValue("123-456"),
            passportIssueDate = ProdUiTextFieldValue("2020-01-01"),
            registrationAddress = ProdUiTextFieldValue("123 Main St"),
            inn = ProdUiTextFieldValue("111222333444"),
            snils = ProdUiTextFieldValue("112-233-445 95"),
            email = ProdUiTextFieldValue("test@example.com"),
            phoneNumber = ProdUiTextFieldValue("+1234567890"),
            postalCode = ProdUiTextFieldValue("100000"),
            employerName = ProdUiTextFieldValue("Company Inc"),
            employerINN = ProdUiTextFieldValue("555666777888"),
            monthlyIncome = ProdUiTextFieldValue("100000"),
            monthlyIncomeCurrency = Currency.RUB,
            loanAmount = ProdUiTextFieldValue("500000"),
            loanAmountCurrency = Currency.RUB,
            loanDurationYears = 5,
            objectToBuy = ProdUiTextFieldValue("House"),
            vehicleToBuy = ProdUiTextFieldValue("Car"),
            leasingGoal = ProdUiTextFieldValue("Office"),
        )

        // WHEN
        val model = state.toOrderModel(id = 1)

        // THEN
        assertNotNull(model)
        assertEquals(1, model.id)
        assertTrue(model.isNew)
        assertEquals(OrderType.CREDIT_CARD, model.type)
        assertEquals("John Doe", model.fullName)
        assertEquals("John", model.firstName)
        assertEquals("Middle", model.secondName)
        assertEquals("Patro", model.patronymicName)
        assertEquals("AB", model.passportSeries)
        assertEquals("123456", model.passportNumber)
        assertEquals("Gov Office", model.passportIssuedBy)
        assertEquals("123-456", model.passportDivisionCode)
        assertEquals("2020-01-01", model.passportIssueDate)
        assertEquals("123 Main St", model.registrationAddress)
        assertEquals("111222333444", model.inn)
        assertEquals("112-233-445 95", model.snils)
        assertEquals("+1234567890", model.phoneNumber)
        assertEquals("test@example.com", model.email)
        assertEquals("100000", model.postalCode)
        assertEquals("Company Inc", model.employerName)
        assertEquals("555666777888", model.employerINN)
        assertEquals(
            MoneyAmount(Currency.RUB, BigDecimal("100000")),
            model.monthlyIncome
        )
        assertEquals(
            MoneyAmount(Currency.RUB, BigDecimal("500000")),
            model.loanAmount
        )
        assertEquals(5, model.loanDurationYears)
        assertEquals("Office", model.leasingGoal)
        assertEquals("House", model.objectToBuy)
        assertEquals("Car", model.vehicleToBuy)
    }

    @Test
    fun toOrderModel_withBlankOptionalFields_shouldMapNullsCorrectly() {
        // GIVEN
        val state = OrderFormScreenState(
            loan = createLoan(),
            fullName = ProdUiTextFieldValue(""),
            firstName = ProdUiTextFieldValue(""),
            secondName = ProdUiTextFieldValue(""),
            patronymicName = ProdUiTextFieldValue(""),
            passportSeries = ProdUiTextFieldValue("AB"),
            passportNumber = ProdUiTextFieldValue("123456"),
            passportIssuedBy = ProdUiTextFieldValue("Gov Office"),
            passportDivisionCode = ProdUiTextFieldValue("123-456"),
            passportIssueDate = ProdUiTextFieldValue("2020-01-01"),
            registrationAddress = ProdUiTextFieldValue("123 Main St"),
            inn = ProdUiTextFieldValue("111222333444"),
            snils = ProdUiTextFieldValue("112-233-445 95"),
            email = ProdUiTextFieldValue(""),
            phoneNumber = ProdUiTextFieldValue("+1234567890"),
            postalCode = ProdUiTextFieldValue(""),
            employerName = ProdUiTextFieldValue("Company Inc"),
            employerINN = ProdUiTextFieldValue("555666777888"),
            monthlyIncome = ProdUiTextFieldValue("100000"),
            monthlyIncomeCurrency = Currency.RUB,
            loanAmount = ProdUiTextFieldValue(""),
            loanAmountCurrency = Currency.RUB,
            loanDurationYears = 0,
            objectToBuy = ProdUiTextFieldValue(""),
            vehicleToBuy = ProdUiTextFieldValue(""),
            leasingGoal = ProdUiTextFieldValue(""),
        )

        // WHEN
        val model = state.toOrderModel()

        // THEN
        assertNotNull(model)
        assertNull(model.fullName)
        assertNull(model.firstName)
        assertNull(model.secondName)
        assertNull(model.patronymicName)
        assertNull(model.email)
        assertNull(model.postalCode)
        assertNull(model.loanAmount)
        assertNull(model.loanDurationYears)
        assertNull(model.leasingGoal)
        assertNull(model.objectToBuy)
        assertNull(model.vehicleToBuy)
    }

    @Test
    fun toOrderModel_withoutLoan_shouldReturnNull() {
        // GIVEN
        val state = OrderFormScreenState(
            loan = null,
            monthlyIncome = ProdUiTextFieldValue("100000"),
        )

        // WHEN
        val model = state.toOrderModel()

        // THEN
        assertNull(model)
    }
}