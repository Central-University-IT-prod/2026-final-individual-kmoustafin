@file:Suppress("MaxLinesLimit")

package com.teils.feature.order.form.presentation.screens.orderform.ui.tabs

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import com.teils.common.loan.calculator.presentation.views.loancalculator.LoanCalculator
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorConfig
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorMode
import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.loans.utils.loan.PaymentType
import com.teils.common.suggestions.presentation.views.TextFieldWithSuggestions
import com.teils.common.suggestions.utils.suggestion.SuggestionsType
import com.teils.core.money.utils.currency.Currency
import com.teils.core.money.utils.money.toFormattedString
import com.teils.core.uikit.presentation.inputs.slider.ProdUiSlider
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextField
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldType
import com.teils.core.uikit.presentation.modifiers.shimmer
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.core.vibration.presentation.provider.LocalProdVibrator
import com.teils.feature.order.form.R
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState
import com.teils.feature.order.form.presentation.screens.orderform.ui.ext.icon
import java.math.BigDecimal
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenCommand.LoanInfoTab as Command

private val DEFAULT_LOAN_CALCULATOR_MAX_AMOUNT = BigDecimal(1_000_000)
private const val DEFAULT_LOAN_CALCULATOR_MAX_DURATION = 10
private const val DURATION_SLIDER_MIN_VALUE = 1

@Composable
internal fun OrderFormLoanInfoTab(
    state: OrderFormScreenState,
    onEvent: (Command) -> Unit,
) {
    val vibrator = LocalProdVibrator.current

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        ProdUiTextField(
            value = state.loanAmount,
            onValueChange = { onEvent(Command.LoanAmount(it)) },
            placeholder = stringResource(R.string.order_form_screen_loan_amount_placeholder),
            type = ProdUiTextFieldType.Money,
            trailingView = {
                Icon(
                    painter = painterResource(state.loanAmountCurrency.icon),
                    contentDescription = null,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {
                                vibrator.vibrate(ProdVibratorMode.MEDIUM_CLICK)
                                onEvent(Command.LoanAmountChangeCurrency)
                            }
                        ),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            },
            modifier = Modifier.fillMaxWidth(),
        )

        state.loan?.maximumAmount?.let { maximumAmount ->
            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = stringResource(
                    if (state.loanAmountCurrency != Currency.RUB)
                        R.string.order_form_screen_loan_maximum_amount_conversion_hint
                    else R.string.order_form_screen_loan_maximum_amount_hint,
                    maximumAmount.toFormattedString(),
                ),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize()
                    .padding(horizontal = 16.dp),
            )
        }

        Spacer(Modifier.height(32.dp))

        state.loan?.maximumDurationYears?.let { maximumDurationYears ->
            ProdUiSlider(
                value = durationYearsToRatio(
                    state.loanDurationYears,
                    maximumDurationYears
                ),
                onValueChange = {
                    vibrator.vibrate(ProdVibratorMode.LIGHT_CLICK)
                    onEvent(
                        Command.LoanDurationYears(
                            ratioToDurationYears(ratio = it, max = maximumDurationYears)
                        )
                    )
                },
                filledTrackColor = Color(state.loan.colorHex.toColorInt()),
            )

            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = pluralStringResource(
                    R.plurals.loan_calculator_duration,
                    state.loanDurationYears,
                    state.loanDurationYears,
                ),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }

        if (state.loan?.type == LoanType.MORTGAGE) {
            Spacer(Modifier.height(32.dp))

            TextFieldWithSuggestions(
                value = state.objectToBuy,
                onValueChange = { onEvent(Command.ObjectToBuy(it)) },
                placeholder = stringResource(
                    R.string.order_form_screen_loan_facility_to_buy_placeholder
                ),
                type = ProdUiTextFieldType.Default,
                suggestionsType = SuggestionsType.ADDRESS,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        if (state.loan?.type == LoanType.CAR) {
            Spacer(Modifier.height(32.dp))

            TextFieldWithSuggestions(
                value = state.vehicleToBuy,
                onValueChange = { onEvent(Command.VehicleToBuy(it)) },
                placeholder = stringResource(
                    R.string.order_form_screen_loan_vehicle_to_buy_placeholder
                ),
                type = ProdUiTextFieldType.Default,
                suggestionsType = SuggestionsType.CAR_BRAND,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        if (state.loan?.type == LoanType.LEASING) {
            Spacer(Modifier.height(32.dp))

            ProdUiTextField(
                value = state.leasingGoal,
                onValueChange = { onEvent(Command.LeasingGoal(it)) },
                placeholder = stringResource(
                    R.string.order_form_screen_loan_leasing_goal_placeholder
                ),
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Spacer(Modifier.height(32.dp))

        ProdUiText(
            text = stringResource(R.string.order_form_screen_loan_calculator_title),
            style = MaterialTheme.typography.titleMedium,
        )

        Spacer(Modifier.height(16.dp))

        state.loan?.let {
            LoanCalculator(
                accentColor = Color(state.loan.colorHex.toColorInt()),
                config = LoanCalculatorConfig(
                    it.name,
                    it.paymentType.loanCalculatorMode,
                    it.maximumAmount?.value ?: DEFAULT_LOAN_CALCULATOR_MAX_AMOUNT,
                    it.maximumDurationYears ?: DEFAULT_LOAN_CALCULATOR_MAX_DURATION,
                    it.interestRate,
                ),
            )
        } ?: Spacer(
            Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(32.dp))
                .shimmer()
        )
    }
}

private val PaymentType.loanCalculatorMode
    get() = when (this) {
        PaymentType.ANNUITY -> LoanCalculatorMode.ANNUITY
        PaymentType.DIFFERENTIATED -> LoanCalculatorMode.DIFFERENTIATED
    }

// Функции для нормализации значения в слайдере с длительностью кредита
private fun durationYearsToRatio(value: Int, max: Int): Float =
    (value - DURATION_SLIDER_MIN_VALUE).toFloat() / (max - DURATION_SLIDER_MIN_VALUE)

private fun ratioToDurationYears(ratio: Float, max: Int): Int =
    (ratio * (max - DURATION_SLIDER_MIN_VALUE)).toInt() + DURATION_SLIDER_MIN_VALUE