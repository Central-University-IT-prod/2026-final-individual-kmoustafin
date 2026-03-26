package com.teils.common.orders.mappers

import com.teils.common.orders.data.mapper.mapToOrderModel
import com.teils.common.orders.utils.order.OrderType
import com.teils.core.database.data.source.local.room.encryption.models.EncryptedString
import com.teils.core.database.data.source.local.room.tables.orders.OrderEntity
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.MoneyAmount
import org.junit.Test
import java.time.LocalDateTime
import kotlin.test.assertEquals
import kotlin.test.assertNull

class OrderEntityMapperTest {

    @Test
    fun mapToOrderModel_shouldMapAllFieldsCorrectly() {
        // GIVEN
        val entity = OrderEntity(
            id = 1,
            isNew = true,
            type = "CREDIT_CARD",
            createdAt = LocalDateTime.parse("2026-02-23T14:30:00"),
            fullName = EncryptedString("John Doe"),
            firstName = EncryptedString("John"),
            secondName = EncryptedString("Middle"),
            patronymicName = EncryptedString("Patro"),
            passportSeries = EncryptedString("AB"),
            passportNumber = EncryptedString("123456"),
            passportIssuedBy = EncryptedString("Gov Office"),
            passportDivisionCode = EncryptedString("123-456"),
            passportIssueDate = EncryptedString("2020-01-01"),
            registrationAddress = EncryptedString("123 Main St"),
            inn = EncryptedString("111222333444"),
            snils = EncryptedString("112-233-445 95"),
            phoneNumber = EncryptedString("+1234567890"),
            email = EncryptedString("test@example.com"),
            postalCode = "100000",
            employerName = "Company Inc",
            employerINN = "555666777888",
            monthlyIncome = EncryptedString("100000"),
            monthlyIncomeCurrency = "RUB",
            loanAmount = "500000",
            loanAmountCurrency = "RUB",
            loanDurationYears = 5,
            leasingGoal = "Office",
            objectToBuy = "House",
            vehicleToBuy = "Car",
        )

        // WHEN
        val model = entity.mapToOrderModel()

        // THEN
        assertEquals(1, model.id)
        assertEquals(true, model.isNew)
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
        val entity = OrderEntity(
            id = 1,
            isNew = false,
            type = "CREDIT_CARD",
            createdAt = LocalDateTime.parse("2026-02-23T14:30:00"),
            fullName = EncryptedString(),
            firstName = EncryptedString(),
            secondName = EncryptedString(),
            patronymicName = EncryptedString(),
            passportSeries = EncryptedString("AB"),
            passportNumber = EncryptedString("123456"),
            passportIssuedBy = EncryptedString("Gov Office"),
            passportDivisionCode = EncryptedString("123-456"),
            passportIssueDate = EncryptedString("2020-01-01"),
            registrationAddress = EncryptedString("123 Main St"),
            inn = EncryptedString("111222333444"),
            snils = EncryptedString("112-233-445 95"),
            phoneNumber = EncryptedString("+1234567890"),
            email = EncryptedString(""),
            postalCode = "",
            employerName = "Company Inc",
            employerINN = "555666777888",
            monthlyIncome = EncryptedString("100000"),
            monthlyIncomeCurrency = "RUB",
            loanAmount = "",
            loanAmountCurrency = "",
            loanDurationYears = 0,
            leasingGoal = "",
            objectToBuy = "",
            vehicleToBuy = "",
        )

        // WHEN
        val model = entity.mapToOrderModel()

        // THEN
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
}