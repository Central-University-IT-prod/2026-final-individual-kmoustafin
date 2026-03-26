package com.teils.common.orders.data.source.local.files.orders.serializers

import com.teils.common.orders.data.source.local.files.orders.dto.OrderFileSourceDto

/** Кастомный сериализатор модели заявки в .csv формат */
internal object OrderCsvSerializer {

    private val headers = listOf(
        "id",
        "type",
        "createdAt",
        "fullName",
        "firstName",
        "secondName",
        "patronymicName",
        "passportSeries",
        "passportNumber",
        "passportIssuedBy",
        "passportDivisionCode",
        "passportIssueDate",
        "registrationAddress",
        "inn",
        "snils",
        "email",
        "phoneNumber",
        "postalCode",
        "employerName",
        "employerINN",
        "monthlyIncome",
        "monthlyIncomeCurrency",
        "loanAmount",
        "loanAmountCurrency",
        "loanDurationYears",
        "objectToBuy",
        "vehicleToBuy",
    )

    fun serialize(value: OrderFileSourceDto): String {
        val values = listOf(
            value.id.toString(),
            value.type,
            value.createdAt,
            value.fullName,
            value.firstName,
            value.secondName,
            value.patronymicName,
            value.passportSeries,
            value.passportNumber,
            value.passportIssuedBy,
            value.passportDivisionCode,
            value.passportIssueDate,
            value.registrationAddress,
            value.inn,
            value.snils,
            value.email,
            value.phoneNumber,
            value.postalCode,
            value.employerName,
            value.employerINN,
            value.monthlyIncome,
            value.monthlyIncomeCurrency,
            value.loanAmount,
            value.loanAmountCurrency,
            value.loanDurationYears,
            value.leasingGoal,
            value.objectToBuy,
            value.vehicleToBuy,
        )

        return buildString {
            appendLine(headers.joinToString(","))
            appendLine(encodeRow(values))
        }
    }

    fun deserialize(content: String): OrderFileSourceDto {
        val lines = content.lines().filter { it.isNotBlank() }
        val data = decodeRow(lines[1])

        return OrderFileSourceDto(
            id = data.getOrNull(0)?.toLongOrNull() ?: 0,
            type = data.getOrNull(1).orEmpty(),
            createdAt = data.getOrNull(2).orEmpty(),
            fullName = data.getOrNull(3).orEmpty(),
            firstName = data.getOrNull(4).orEmpty(),
            secondName = data.getOrNull(5).orEmpty(),
            patronymicName = data.getOrNull(6).orEmpty(),
            passportSeries = data.getOrNull(7).orEmpty(),
            passportNumber = data.getOrNull(8).orEmpty(),
            passportIssuedBy = data.getOrNull(9).orEmpty(),
            passportDivisionCode = data.getOrNull(10).orEmpty(),
            passportIssueDate = data.getOrNull(11).orEmpty(),
            registrationAddress = data.getOrNull(12).orEmpty(),
            inn = data.getOrNull(13).orEmpty(),
            snils = data.getOrNull(14).orEmpty(),
            email = data.getOrNull(15).orEmpty(),
            phoneNumber = data.getOrNull(16).orEmpty(),
            postalCode = data.getOrNull(17).orEmpty(),
            employerName = data.getOrNull(18).orEmpty(),
            employerINN = data.getOrNull(19).orEmpty(),
            monthlyIncome = data.getOrNull(20).orEmpty(),
            monthlyIncomeCurrency = data.getOrNull(21).orEmpty(),
            loanAmount = data.getOrNull(22).orEmpty(),
            loanAmountCurrency = data.getOrNull(23).orEmpty(),
            loanDurationYears = data.getOrNull(24).orEmpty(),
            leasingGoal = data.getOrNull(25).orEmpty(),
            objectToBuy = data.getOrNull(26).orEmpty(),
            vehicleToBuy = data.getOrNull(27).orEmpty(),
        )
    }

    private fun encodeRow(values: List<String>): String =
        values.joinToString(",") { value ->
            "\"${value.replace("\"", "\"\"")}\""
        }

    private fun decodeRow(row: String): List<String> =
        row.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)".toRegex())
            .map { it.trim().removeSurrounding("\"").replace("\"\"", "\"") }
}