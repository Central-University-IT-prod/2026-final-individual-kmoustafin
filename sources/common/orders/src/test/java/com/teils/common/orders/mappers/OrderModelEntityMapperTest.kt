package com.teils.common.orders.mappers

import com.teils.common.orders.data.mapper.mapToOrderEntity
import com.teils.common.orders.utils.order.OrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import org.junit.Test
import java.time.LocalDateTime
import kotlin.test.assertEquals

class OrderModelEntityMapperTest {

    @Test
    fun mapToOrderEntity_shouldMapAllFieldsCorrectly() {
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
        val entity = model.mapToOrderEntity()

        // THEN
        assertEquals(1, entity.id)
        assertEquals(true, entity.isNew)
        assertEquals("CREDIT_CARD", entity.type)
        assertEquals(LocalDateTime.parse("2026-02-23T14:30:00"), entity.createdAt)
        assertEquals("John Doe", entity.fullName.value)
        assertEquals("John", entity.firstName.value)
        assertEquals("Middle", entity.secondName.value)
        assertEquals("Patro", entity.patronymicName.value)
        assertEquals("AB", entity.passportSeries.value)
        assertEquals("123456", entity.passportNumber.value)
        assertEquals("Gov Office", entity.passportIssuedBy.value)
        assertEquals("123-456", entity.passportDivisionCode.value)
        assertEquals("2020-01-01", entity.passportIssueDate.value)
        assertEquals("123 Main St", entity.registrationAddress.value)
        assertEquals("111222333444", entity.inn.value)
        assertEquals("112-233-445 95", entity.snils.value)
        assertEquals("test@example.com", entity.email.value)
        assertEquals("+1234567890", entity.phoneNumber.value)
        assertEquals("100000", entity.postalCode)
        assertEquals("Company Inc", entity.employerName)
        assertEquals("555666777888", entity.employerINN)
        assertEquals("100000", entity.monthlyIncome.value)
        assertEquals("RUB", entity.monthlyIncomeCurrency)
        assertEquals("500000", entity.loanAmount)
        assertEquals("RUB", entity.loanAmountCurrency)
        assertEquals(5, entity.loanDurationYears)
        assertEquals("Office", entity.leasingGoal)
        assertEquals("House", entity.objectToBuy)
        assertEquals("Car", entity.vehicleToBuy)
    }

    @Test
    fun mapToOrderEntity_withNullAndEmptyFields_shouldMapDefaultsCorrectly() {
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
            phoneNumber = "0000000000",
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
        val entity = model.mapToOrderEntity()

        // THEN
        assertEquals("", entity.fullName.value)
        assertEquals("", entity.firstName.value)
        assertEquals("", entity.secondName.value)
        assertEquals("", entity.patronymicName.value)
        assertEquals("", entity.email.value)
        assertEquals("", entity.postalCode)
        assertEquals("", entity.loanAmount)
        assertEquals("", entity.loanAmountCurrency)
        assertEquals(0, entity.loanDurationYears)
        assertEquals("", entity.leasingGoal)
        assertEquals("", entity.objectToBuy)
        assertEquals("", entity.vehicleToBuy)
    }
}