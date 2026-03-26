package com.teils.common.orders.mappers

import com.teils.common.orders.data.mapper.mapToOrderDto
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import org.junit.Test
import java.time.LocalDateTime
import kotlin.test.assertEquals

class OrderModelDtoMapperTest {

    @Test
    fun mapToOrderDto_shouldMapAllFieldsCorrectly() {
        // GIVEN
        val model = OrderModel(
            id = 1,
            isNew = true,
            type = OrderType.CREDIT_CARD,
            createdAt = LocalDateTime.parse("2026-02-23T14:30:00"),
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
            email = "test@example.com",
            phoneNumber = "+1234567890",
            postalCode = "100000",
            employerName = "Company Inc",
            employerINN = "555666777888",
            monthlyIncome = MoneyAmount(Currency.RUB, 100000.toBigDecimal()),
            loanAmount = MoneyAmount(Currency.RUB, 500000.toBigDecimal()),
            loanDurationYears = 5,
            leasingGoal = "Office",
            objectToBuy = "House",
            vehicleToBuy = "Car",
        )

        // WHEN
        val dto = model.mapToOrderDto()

        // THEN
        assertEquals(1, dto.id)
        assertEquals("CREDIT_CARD", dto.type)
        assertEquals("2026-02-23T14:30:00", dto.createdAt)
        assertEquals("John Doe", dto.fullName)
        assertEquals("John", dto.firstName)
        assertEquals("Middle", dto.secondName)
        assertEquals("Patro", dto.patronymicName)
        assertEquals("AB", dto.passportSeries)
        assertEquals("123456", dto.passportNumber)
        assertEquals("Gov Office", dto.passportIssuedBy)
        assertEquals("123-456", dto.passportDivisionCode)
        assertEquals("2020-01-01", dto.passportIssueDate)
        assertEquals("123 Main St", dto.registrationAddress)
        assertEquals("111222333444", dto.inn)
        assertEquals("112-233-445 95", dto.snils)
        assertEquals("test@example.com", dto.email)
        assertEquals("+1234567890", dto.phoneNumber)
        assertEquals("100000", dto.postalCode)
        assertEquals("Company Inc", dto.employerName)
        assertEquals("555666777888", dto.employerINN)
        assertEquals("100000", dto.monthlyIncome)
        assertEquals("RUB", dto.monthlyIncomeCurrency)
        assertEquals("500000", dto.loanAmount)
        assertEquals("RUB", dto.loanAmountCurrency)
        assertEquals("5", dto.loanDurationYears)
        assertEquals("Office", dto.leasingGoal)
        assertEquals("House", dto.objectToBuy)
        assertEquals("Car", dto.vehicleToBuy)
    }

    @Test
    fun mapToOrderDto_withNullAndEmptyFields_shouldMapEmptyStringsCorrectly() {
        // GIVEN
        val model = OrderModel(
            id = 1,
            isNew = false,
            type = OrderType.CREDIT_CARD,
            createdAt = LocalDateTime.parse("2026-02-23T14:30:00"),
            fullName = null,
            firstName = null,
            secondName = null,
            patronymicName = null,
            passportSeries = "AB",
            passportNumber = "123456",
            passportIssuedBy = "Gov Office",
            passportDivisionCode = "123-456",
            passportIssueDate = "2020-01-01",
            registrationAddress = "123 Main St",
            inn = "111222333444",
            snils = "112-233-445 95",
            email = null,
            phoneNumber = "+1234567890",
            postalCode = null,
            employerName = "Company Inc",
            employerINN = "555666777888",
            monthlyIncome = MoneyAmount(Currency.RUB, 100000.toBigDecimal()),
            loanAmount = null,
            loanDurationYears = null,
            leasingGoal = null,
            objectToBuy = null,
            vehicleToBuy = null,
        )

        // WHEN
        val dto = model.mapToOrderDto()

        // THEN
        assertEquals("", dto.fullName)
        assertEquals("", dto.firstName)
        assertEquals("", dto.secondName)
        assertEquals("", dto.patronymicName)
        assertEquals("", dto.email)
        assertEquals("", dto.postalCode)
        assertEquals("", dto.loanAmount)
        assertEquals("", dto.loanAmountCurrency)
        assertEquals("", dto.loanDurationYears)
        assertEquals("", dto.leasingGoal)
        assertEquals("", dto.objectToBuy)
        assertEquals("", dto.vehicleToBuy)
    }
}