package com.teils.feature.order.form.presentation.screens.orderform.ui.tabs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.suggestions.presentation.views.TextFieldWithSuggestions
import com.teils.common.suggestions.utils.suggestion.SuggestionsType
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextField
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldType
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.core.vibration.presentation.provider.LocalProdVibrator
import com.teils.feature.order.form.R
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState
import com.teils.feature.order.form.presentation.screens.orderform.ui.ext.icon
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenCommand.PersonalInfoTab as Command

@Composable
internal fun OrderFormPersonalInfoTab(
    state: OrderFormScreenState,
    onEvent: (Command) -> Unit,
) {
    val vibrator = LocalProdVibrator.current

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ProdUiText(
            text = stringResource(R.string.order_form_screen_personal_info_contacts_title),
            style = MaterialTheme.typography.titleMedium,
        )

        if (state.loan?.type != LoanType.CREDIT_CARD) {
            TextFieldWithSuggestions(
                value = state.email,
                onValueChange = { onEvent(Command.Email(it)) },
                placeholder = stringResource(R.string.order_form_screen_email_placeholder),
                type = ProdUiTextFieldType.Email,
                suggestionsType = SuggestionsType.EMAIL,
                modifier = Modifier.fillMaxWidth(),
            )
        } else {
            TextFieldWithSuggestions(
                value = state.postalCode,
                onValueChange = { onEvent(Command.PostalCode(it)) },
                placeholder = stringResource(R.string.order_form_screen_postal_code_placeholder),
                type = ProdUiTextFieldType.PostalCode,
                suggestionsType = SuggestionsType.POSTAL_UNIT,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        ProdUiTextField(
            value = state.phoneNumber,
            onValueChange = { onEvent(Command.PhoneNumber(it)) },
            placeholder = stringResource(R.string.order_form_screen_phone_number_placeholder),
            type = ProdUiTextFieldType.Phone,
            modifier = Modifier.fillMaxWidth(),
        )

        ProdUiText(
            text = stringResource(R.string.order_form_screen_personal_info_employer_title),
            style = MaterialTheme.typography.titleMedium,
        )

        TextFieldWithSuggestions(
            value = state.employerName,
            onValueChange = { onEvent(Command.EmployerName(it)) },
            placeholder = stringResource(R.string.order_form_screen_employer_name_placeholder),
            type = ProdUiTextFieldType.Default,
            suggestionsType = SuggestionsType.COMPANY,
            modifier = Modifier.fillMaxWidth(),
        )

        ProdUiTextField(
            value = state.employerINN,
            onValueChange = { onEvent(Command.EmployerINN(it)) },
            placeholder = stringResource(R.string.order_form_screen_employer_inn_placeholder),
            type = ProdUiTextFieldType.INN,
            modifier = Modifier.fillMaxWidth(),
        )

        ProdUiText(
            text = stringResource(R.string.order_form_screen_personal_info_property_title),
            style = MaterialTheme.typography.titleMedium,
        )

        ProdUiTextField(
            value = state.monthlyIncome,
            onValueChange = { onEvent(Command.MonthlyIncome(it)) },
            placeholder = stringResource(R.string.order_form_screen_monthly_income_placeholder),
            type = ProdUiTextFieldType.Money,
            trailingView = {
                Icon(
                    painter = painterResource(state.monthlyIncomeCurrency.icon),
                    contentDescription = null,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {
                                vibrator.vibrate(ProdVibratorMode.MEDIUM_CLICK)
                                onEvent(Command.MonthlyIncomeChangeCurrency)
                            }
                        ),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}