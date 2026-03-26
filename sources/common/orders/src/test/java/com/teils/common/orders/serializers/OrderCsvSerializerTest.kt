package com.teils.common.orders.serializers

import com.teils.common.orders.data.source.local.files.orders.dto.OrderFileSourceDto
import com.teils.common.orders.data.source.local.files.orders.serializers.OrderCsvSerializer
import org.junit.Test
import kotlin.test.assertEquals

class OrderCsvSerializerTest {

    @Test
    fun serialize_shouldCorrectlyEncodeAllFields() {
        // GIVEN
        val order = OrderFileSourceDto(
            id = 1,
            type = "loan, special",
            createdAt = "2026-02-23T12:00:00",
            fullName = "Ivan \"The Great\" Ivanov",
            firstName = "Ivan",
            secondName = "Ivanovich",
            patronymicName = "Ivanovich",
            passportSeries = "12\"34",
            passportNumber = "567,890",
            passportIssuedBy = "MVD",
            passportDivisionCode = "770-001",
            passportIssueDate = "2010-01-01",
            registrationAddress = "Moscow, Red Square 1",
            inn = "1234567890",
            snils = "123-456-789 00",
            email = "ivan@example.com",
            phoneNumber = "+79161234567",
            postalCode = "101000",
            employerName = "ACME, Corp",
            employerINN = "9876543210",
            monthlyIncome = "100000",
            monthlyIncomeCurrency = "RUB",
            loanAmount = "500000",
            loanAmountCurrency = "RUB",
            loanDurationYears = "5",
            leasingGoal = "Office",
            objectToBuy = "Apartment, \"Luxury\"",
            vehicleToBuy = "Car",
        )

        // WHEN
        val csv = OrderCsvSerializer.serialize(order)
        val lines = csv.lines().filter { it.isNotBlank() }
        val row = lines[1]

        // THEN
        assert(row.contains("\"1\""))
        assert(row.contains("\"loan, special\""))
        assert(row.contains("\"2026-02-23T12:00:00\""))
        assert(row.contains("\"Ivan \"\"The Great\"\" Ivanov\""))
        assert(row.contains("\"Ivan\""))
        assert(row.contains("\"Ivanovich\""))
        assert(row.contains("\"Ivanovich\""))
        assert(row.contains("\"12\"\"34\""))
        assert(row.contains("\"567,890\""))
        assert(row.contains("\"MVD\""))
        assert(row.contains("\"770-001\""))
        assert(row.contains("\"2010-01-01\""))
        assert(row.contains("\"Moscow, Red Square 1\""))
        assert(row.contains("\"1234567890\""))
        assert(row.contains("\"123-456-789 00\""))
        assert(row.contains("\"ivan@example.com\""))
        assert(row.contains("\"+79161234567\""))
        assert(row.contains("\"101000\""))
        assert(row.contains("\"ACME, Corp\""))
        assert(row.contains("\"9876543210\""))
        assert(row.contains("\"100000\""))
        assert(row.contains("\"RUB\""))
        assert(row.contains("\"500000\""))
        assert(row.contains("\"RUB\""))
        assert(row.contains("\"5\""))
        assert(row.contains("\"Office\""))
        assert(row.contains("\"Apartment, \"\"Luxury\"\"\""))
        assert(row.contains("\"Car\""))
    }

    @Test
    fun deserialize_shouldCorrectlyDecodeAllFields() {
        // GIVEN
        val csvContent = """
            id,type,createdAt,fullName,firstName,secondName,patronymicName,passportSeries,passportNumber,passportIssuedBy,passportDivisionCode,passportIssueDate,registrationAddress,inn,snils,email,phoneNumber,postalCode,employerName,employerINN,monthlyIncome,monthlyIncomeCurrency,loanAmount,loanAmountCurrency,loanDurationYears,objectToBuy,vehicleToBuy
            "1","loan, special","2026-02-23T12:00:00","Ivanov Ivan Ivanovich","Ivan","Ivanov","Ivanovich","12""34","567,890","MVD","770-001","2010-01-01","Moscow, Red Square 1","1234567890","123-456-789 00","ivan@example.com","+79161234567","101000","ACME, Corp","9876543210","100000","RUB","500000","RUB","5","Office","Apartment, Luxury","Car"
        """.trimIndent()

        // WHEN
        val order = OrderCsvSerializer.deserialize(csvContent)

        // THEN
        assertEquals(1, order.id)
        assertEquals("loan, special", order.type)
        assertEquals("2026-02-23T12:00:00", order.createdAt)
        assertEquals("Ivanov Ivan Ivanovich", order.fullName)
        assertEquals("Ivan", order.firstName)
        assertEquals("Ivanov", order.secondName)
        assertEquals("Ivanovich", order.patronymicName)
        assertEquals("12\"34", order.passportSeries)
        assertEquals("567,890", order.passportNumber)
        assertEquals("MVD", order.passportIssuedBy)
        assertEquals("770-001", order.passportDivisionCode)
        assertEquals("2010-01-01", order.passportIssueDate)
        assertEquals("Moscow, Red Square 1", order.registrationAddress)
        assertEquals("1234567890", order.inn)
        assertEquals("123-456-789 00", order.snils)
        assertEquals("ivan@example.com", order.email)
        assertEquals("+79161234567", order.phoneNumber)
        assertEquals("101000", order.postalCode)
        assertEquals("ACME, Corp", order.employerName)
        assertEquals("9876543210", order.employerINN)
        assertEquals("100000", order.monthlyIncome)
        assertEquals("RUB", order.monthlyIncomeCurrency)
        assertEquals("500000", order.loanAmount)
        assertEquals("RUB", order.loanAmountCurrency)
        assertEquals("5", order.loanDurationYears)
        assertEquals("Office", order.leasingGoal)
        assertEquals("Apartment, Luxury", order.objectToBuy)
        assertEquals("Car", order.vehicleToBuy)
    }

    @Test
    fun serializeAndDeserialize_shouldPreserveAllFields() {
        // GIVEN
        val originalOrder = OrderFileSourceDto(
            id = 2,
            type = "special, type",
            createdAt = "2026-02-23T15:00:00",
            fullName = "Anna \"Queen\" Petrova",
            firstName = "Anna",
            secondName = "Sergeevna",
            patronymicName = "Sergeevna",
            passportSeries = "43\"21",
            passportNumber = "098,765",
            passportIssuedBy = "MVD",
            passportDivisionCode = "770-002",
            passportIssueDate = "2015-05-05",
            registrationAddress = "Saint Petersburg, Nevsky 10",
            inn = "0987654321",
            snils = "987-654-321 00",
            email = "anna@example.com",
            phoneNumber = "+79261234567",
            postalCode = "191000",
            employerName = "Globex, Inc",
            employerINN = "1234567890",
            monthlyIncome = "120000",
            monthlyIncomeCurrency = "RUB",
            loanAmount = "1000000",
            loanAmountCurrency = "RUB",
            loanDurationYears = "10",
            leasingGoal = "Office",
            objectToBuy = "House, \"Premium\"",
            vehicleToBuy = "SUV",
        )

        // WHEN
        val csv = OrderCsvSerializer.serialize(originalOrder)
        val deserializedOrder = OrderCsvSerializer.deserialize(csv)

        // THEN
        assertEquals(originalOrder, deserializedOrder)
    }
}