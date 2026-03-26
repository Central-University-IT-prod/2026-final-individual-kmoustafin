package com.teils.feature.order.details.presentation.screens.orderdetails.views.table

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.money.utils.money.toFormattedString
import com.teils.core.time.utils.localdatetime.toFormattedString
import com.teils.feature.order.details.R

@Composable
internal fun configureTableRows(
    order: OrderModel,
    similarOrders: List<OrderModel>,
): List<List<String>> {

    val allOrders = listOf(order) + similarOrders

    val headerRow = listOf(
        stringResource(R.string.order_details_screen_created_at),
        stringResource(
            R.string.order_details_screen_current,
            order.createdAt.toFormattedString()
        )
    ) + similarOrders.map { it.createdAt.toFormattedString() }

    @Composable
    fun createRowValue(value: String?): String? = value?.takeIf { it.isNotBlank() }

    val rows: List<Pair<Int, (OrderModel) -> String?>> = listOf(
        R.string.order_details_screen_full_name to { it.fullName },
        R.string.order_details_screen_first_name to { it.firstName },
        R.string.order_details_screen_second_name to { it.secondName },
        R.string.order_details_screen_patronymic_name to { it.patronymicName },
        R.string.order_details_screen_passport_series to { it.passportSeries },
        R.string.order_details_screen_passport_number to { it.passportNumber },
        R.string.order_details_screen_passport_issued_by to { it.passportIssuedBy },
        R.string.order_details_screen_passport_division_code to { it.passportDivisionCode },
        R.string.order_details_screen_passport_issue_date to { it.passportIssueDate },
        R.string.order_details_screen_registration_address to { it.registrationAddress },
        R.string.order_details_screen_inn to { it.inn },
        R.string.order_details_screen_snils to { it.snils },
        R.string.order_details_screen_phone_number to { it.phoneNumber },
        R.string.order_details_screen_email to { it.email },
        R.string.order_details_screen_postal_code to { it.postalCode },
        R.string.order_details_screen_employer_name to { it.employerName },
        R.string.order_details_screen_employer_inn to { it.employerINN },
        R.string.order_details_screen_monthly_income to { it.monthlyIncome.toFormattedString() },
        R.string.order_details_screen_loan_amount to { it.loanAmount?.toFormattedString() },
        R.string.order_details_screen_loan_duration_years to { it.loanDurationYears?.toString() },
        R.string.order_details_screen_leasing_goal to { it.leasingGoal },
        R.string.order_details_screen_facility_to_buy to { it.objectToBuy },
        R.string.order_details_screen_vehicle_to_buy to { it.vehicleToBuy },
    )

    val tableRows = rows.mapNotNull { (labelRes, extractor) ->
        val rowValues = allOrders.map { createRowValue(extractor(it)) ?: "" }
        if (rowValues.all { it.isEmpty() }) null
        else listOf(stringResource(labelRes)) + rowValues
    }

    return listOf(headerRow) + tableRows
}