package com.teils.feature.order.preview.presentation.screens.orderpreview.views.table

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.money.utils.money.toFormattedString
import com.teils.feature.order.preview.R

@Composable
internal fun OrderModel.toTableRows(): List<List<String>> {

    @Composable
    fun createRow(labelResId: Int, value: String?): List<String>? =
        value?.takeIf { it.isNotBlank() }?.let { listOf(stringResource(labelResId), it) }

    return listOfNotNull(
        createRow(R.string.order_preview_screen_full_name, fullName),
        createRow(R.string.order_preview_screen_first_name, firstName),
        createRow(R.string.order_preview_screen_second_name, secondName),
        createRow(R.string.order_preview_screen_patronymic_name, patronymicName),
        createRow(R.string.order_preview_screen_passport_series, passportSeries),
        createRow(R.string.order_preview_screen_passport_number, passportNumber),
        createRow(R.string.order_preview_screen_passport_issued_by, passportIssuedBy),
        createRow(R.string.order_preview_screen_passport_division_code, passportDivisionCode),
        createRow(R.string.order_preview_screen_passport_issue_date, passportIssueDate),
        createRow(R.string.order_preview_screen_registration_address, registrationAddress),
        createRow(R.string.order_preview_screen_inn, inn),
        createRow(R.string.order_preview_screen_snils, snils),
        createRow(R.string.order_preview_screen_email, email),
        createRow(R.string.order_preview_screen_postal_code, postalCode),
        createRow(R.string.order_preview_screen_phone_number, phoneNumber),
        createRow(R.string.order_preview_screen_employer_name, employerName),
        createRow(R.string.order_preview_screen_employer_inn, employerINN),
        createRow(R.string.order_preview_screen_monthly_income, monthlyIncome.toFormattedString()),
        createRow(R.string.order_preview_screen_loan_amount, loanAmount?.toFormattedString()),
        createRow(R.string.order_preview_screen_loan_duration_years, loanDurationYears?.toString()),
        createRow(R.string.order_preview_screen_leasing_goal, leasingGoal),
        createRow(R.string.order_preview_screen_facility_to_buy, objectToBuy),
        createRow(R.string.order_preview_screen_vehicle_to_buy, vehicleToBuy),
    )
}