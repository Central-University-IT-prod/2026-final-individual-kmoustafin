@file:Suppress("MaxLinesLimit")

package com.teils.feature.order.form.presentation.screens.orderform.ui.tabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.suggestions.presentation.views.TextFieldWithSuggestions
import com.teils.common.suggestions.utils.suggestion.SuggestionsType
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextField
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldType
import com.teils.feature.order.form.R
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenCommand.PassportInfoTab as Command

@Composable
internal fun OrderFormPassportTab(
    state: OrderFormScreenState,
    onEvent: (Command) -> Unit,
) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        if (state.loan?.type == LoanType.CAR) {
            TextFieldWithSuggestions(
                value = state.secondName,
                onValueChange = { onEvent(Command.SecondName(it)) },
                placeholder = stringResource(
                    R.string.order_form_screen_passport_second_name_placeholder
                ),
                type = ProdUiTextFieldType.SingleName,
                suggestionsType = SuggestionsType.NAME,
                modifier = Modifier.fillMaxWidth(),
            )

            TextFieldWithSuggestions(
                value = state.firstName,
                onValueChange = { onEvent(Command.FirstName(it)) },
                placeholder = stringResource(
                    R.string.order_form_screen_passport_first_name_placeholder
                ),
                type = ProdUiTextFieldType.SingleName,
                suggestionsType = SuggestionsType.NAME,
                modifier = Modifier.fillMaxWidth(),
            )

            TextFieldWithSuggestions(
                value = state.patronymicName,
                onValueChange = { onEvent(Command.Patronymic(it)) },
                placeholder = stringResource(
                    R.string.order_form_screen_passport_patronymic_name_placeholder
                ),
                type = ProdUiTextFieldType.SingleName,
                suggestionsType = SuggestionsType.NAME,
                modifier = Modifier.fillMaxWidth(),
            )
        } else {
            TextFieldWithSuggestions(
                value = state.fullName,
                onValueChange = { onEvent(Command.FullName(it)) },
                placeholder = stringResource(R.string.order_form_screen_passport_full_name_placeholder),
                type = ProdUiTextFieldType.FullName,
                suggestionsType = SuggestionsType.NAME,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Row {
            ProdUiTextField(
                value = state.passportSeries,
                onValueChange = { onEvent(Command.PassportSeries(it)) },
                placeholder = stringResource(R.string.order_form_screen_passport_series_placeholder),
                type = ProdUiTextFieldType.PassportSeries,
                modifier = Modifier.weight(1f),
            )

            Spacer(Modifier.width(16.dp))

            ProdUiTextField(
                value = state.passportNumber,
                onValueChange = { onEvent(Command.PassportNumber(it)) },
                placeholder = stringResource(R.string.order_form_screen_passport_number_placeholder),
                type = ProdUiTextFieldType.PassportNumber,
                modifier = Modifier.weight(1f),
            )
        }

        TextFieldWithSuggestions(
            value = state.registrationAddress,
            onValueChange = { onEvent(Command.RegistrationAddress(it)) },
            placeholder = stringResource(
                R.string.order_form_screen_passport_registration_address_placeholder
            ),
            type = ProdUiTextFieldType.Default,
            suggestionsType = SuggestionsType.ADDRESS,
            modifier = Modifier.fillMaxWidth(),
        )

        ProdUiTextField(
            value = state.passportIssueDate,
            onValueChange = { onEvent(Command.PassportIssueDate(it)) },
            placeholder = stringResource(
                R.string.order_form_screen_passport_issue_date_placeholder
            ),
            type = ProdUiTextFieldType.Date,
            modifier = Modifier.fillMaxWidth(),
        )

        TextFieldWithSuggestions(
            value = state.passportIssuedBy,
            onValueChange = { onEvent(Command.PassportIssuedBy(it)) },
            placeholder = stringResource(R.string.order_form_screen_passport_issued_by_placeholder),
            type = ProdUiTextFieldType.Default,
            suggestionsType = SuggestionsType.FMS_UNIT,
            modifier = Modifier.fillMaxWidth(),
        )

        ProdUiTextField(
            value = state.passportDivisionCode,
            onValueChange = { onEvent(Command.PassportDivisionCode(it)) },
            placeholder = stringResource(
                R.string.order_form_screen_passport_division_code_placeholder
            ),
            type = ProdUiTextFieldType.PassportDivisionCode,
            modifier = Modifier.fillMaxWidth(),
        )

        ProdUiTextField(
            value = state.inn,
            onValueChange = { onEvent(Command.INN(it)) },
            placeholder = stringResource(R.string.order_form_screen_passport_inn_placeholder),
            type = ProdUiTextFieldType.INN,
            modifier = Modifier.fillMaxWidth(),
        )

        ProdUiTextField(
            value = state.snils,
            onValueChange = { onEvent(Command.SNILS(it)) },
            placeholder = stringResource(R.string.order_form_screen_passport_snils_placeholder),
            type = ProdUiTextFieldType.SNILS,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}