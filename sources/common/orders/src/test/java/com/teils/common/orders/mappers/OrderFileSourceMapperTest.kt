package com.teils.common.orders.mappers

import com.teils.common.orders.data.mapper.mapToOrderModel
import com.teils.common.orders.data.source.local.files.orders.dto.OrderFileSourceDto
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import org.junit.Test
import java.time.LocalDateTime
import kotlin.test.assertEquals

class OrderFileSourceMapperTest {

    @Test
    fun mapToOrderModel_shouldMapAllFieldsCorrectly() {
        // GIVEN
        val dto = OrderFileSourceDto(
            id = 1,
            type = "CREDIT_CARD",
            createdAt = "2026-02-23T14:30:00",
            fullName = "John Doe",
            firstName = "John",
            secondName = "Middle",
            patronymicName = "Patro",
            passportSeries = "AB",
            passportNumber = "123456",
            passportIssuedBy = "Gov Office",
            passportDivisionCode = "123-456",
            passportIssueDate = "2020-01-01",
            registrationAddress = "123 Main St",
            inn = "111222333444",
            snils = "112-233-445 95",
            phoneNumber = "+1234567890",
            email = "test@example.com",
            postalCode = "100000",
            employerName = "Company Inc",
            employerINN = "555666777888",
            monthlyIncome = "100000",
            monthlyIncomeCurrency = "RUB",
            loanAmount = "500000",
            loanAmountCurrency = "RUB",
            loanDurationYears = "5",
            leasingGoal = "Office",
            objectToBuy = "House",
            vehicleToBuy = "Car",
        )

        // WHEN
        val model = dto.mapToOrderModel()

        // THEN
        assertEquals(1, model.id)
        assertEquals(OrderType.CREDIT_CARD, model.type)
        assertEquals(LocalDateTime.parse("2026-02-23T14:30:00"), model.createdAt)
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
        assertEquals(MoneyAmount(Currency.RUB, 100000.toBigDecimal()), model.monthlyIncome)
        assertEquals(MoneyAmount(Currency.RUB, 500000.toBigDecimal()), model.loanAmount)
        assertEquals(5, model.loanDurationYears)
        assertEquals("Office", model.leasingGoal)
        assertEquals("House", model.objectToBuy)
        assertEquals("Car", model.vehicleToBuy)
    }

    @Test
    fun mapToOrderModel_withBlankOptionalFields_shouldMapNullsCorrectly() {
        // GIVEN
        val dto = OrderFileSourceDto(
            id = 1,
            type = "CREDIT_CARD",
            createdAt = "2026-02-23T14:30:00",
            fullName = "",
            firstName = "",
            secondName = "",
            patronymicName = "",
            passportSeries = "AB",
            passportNumber = "123456",
            passportIssuedBy = "Gov Office",
            passportDivisionCode = "123-456",
            passportIssueDate = "2020-01-01",
            registrationAddress = "123 Main St",
            inn = "111222333444",
            snils = "112-233-445 95",
            phoneNumber = "+1234567890",
            email = "",
            postalCode = "",
            employerName = "Company Inc",
            employerINN = "555666777888",
            monthlyIncome = "100000",
            monthlyIncomeCurrency = "RUB",
            loanAmount = "",
            loanAmountCurrency = "",
            loanDurationYears = "",
            leasingGoal = "",
            objectToBuy = "",
            vehicleToBuy = "",
        )

        // WHEN
        val model = dto.mapToOrderModel()

        // THEN
        assertEquals(null, model.fullName)
        assertEquals(null, model.firstName)
        assertEquals(null, model.secondName)
        assertEquals(null, model.patronymicName)
        assertEquals(null, model.email)
        assertEquals(null, model.postalCode)
        assertEquals(null, model.loanAmount)
        assertEquals(null, model.loanDurationYears)
        assertEquals(null, model.leasingGoal)
        assertEquals(null, model.objectToBuy)
        assertEquals(null, model.vehicleToBuy)
    }
}