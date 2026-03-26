package com.teils.common.loan.calculator.presentation.views.loancalculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.loan.calculator.R
import com.teils.common.loan.calculator.presentation.views.loancalculator.views.LoanCalculatorResultView
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorConfig
import com.teils.core.money.utils.money.toFormattedString
import com.teils.core.uikit.presentation.inputs.slider.ProdUiSlider
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.core.vibration.presentation.provider.LocalProdVibrator
import java.math.BigDecimal
import java.math.RoundingMode

private val AMOUNT_SLIDER_MIN_VALUE = BigDecimal(25_000)
private val AMOUNT_SLIDER_STEP = BigDecimal(25_000)
private const val DURATION_SLIDER_MIN_VALUE = 1

@Composable
internal fun LoanCalculatorView(
    accentColor: Color,
    config: LoanCalculatorConfig,
    modifier: Modifier = Modifier,
    viewModel: LoanCalculatorViewModel =
        hiltViewModel<LoanCalculatorViewModel, LoanCalculatorViewModel.Factory>(
            creationCallback = { it.create(config) },
        ),
) {
    val result by viewModel.result.collectAsStateWithLifecycle()
    val selectedDurationYears by viewModel.selectedDurationYears.collectAsStateWithLifecycle()
    val selectedAmount by viewModel.selectedAmount.collectAsStateWithLifecycle()

    val vibrator = LocalProdVibrator.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(24.dp),
    ) {
        LoanCalculatorResultView(result)

        Spacer(modifier = Modifier.height(24.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            ProdUiSlider(
                value = amountToRatio(selectedAmount, config.maxAmount),
                onValueChange = {
                    vibrator.vibrate(ProdVibratorMode.LIGHT_CLICK)
                    ratioToAmount(
                        ratio = it,
                        max = config.maxAmount,
                    ).let(viewModel::updateSelectedAmount)
                },
                filledTrackColor = accentColor,
            )

            Spacer(modifier = Modifier.height(8.dp))

            ProdUiText(
                text = stringResource(
                    R.string.loan_calculator_amount,
                    selectedAmount.toFormattedString(),
                ),
                style = MaterialTheme.typography.bodyMedium,
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            ProdUiSlider(
                value = durationYearsToRatio(
                    selectedDurationYears,
                    config.maxDurationYears
                ),
                onValueChange = {
                    vibrator.vibrate(ProdVibratorMode.LIGHT_CLICK)
                    ratioToDurationYears(
                        ratio = it,
                        max = config.maxDurationYears,
                    ).let(viewModel::updateSelectedNumberOfYears)
                },
                filledTrackColor = accentColor,
            )

            Spacer(modifier = Modifier.height(8.dp))

            ProdUiText(
                text = pluralStringResource(
                    R.plurals.loan_calculator_duration,
                    selectedDurationYears,
                    selectedDurationYears,
                ),
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}


// Функции для нормализации значения в слайдере с суммой кредита
private fun amountToRatio(value: BigDecimal, max: BigDecimal): Float =
    value.subtract(AMOUNT_SLIDER_MIN_VALUE)
        .divide(max.subtract(AMOUNT_SLIDER_MIN_VALUE), 10, RoundingMode.HALF_UP)
        .toFloat()

private fun ratioToAmount(
    ratio: Float,
    max: BigDecimal,
): BigDecimal {
    val rawValue = (max - AMOUNT_SLIDER_MIN_VALUE) * ratio.toBigDecimal() + AMOUNT_SLIDER_MIN_VALUE
    return (rawValue / AMOUNT_SLIDER_STEP).setScale(0, RoundingMode.HALF_UP) * AMOUNT_SLIDER_STEP
}


// Функции для нормализации значения в слайдере с длительностью кредита
private fun durationYearsToRatio(value: Int, max: Int): Float =
    (value - DURATION_SLIDER_MIN_VALUE).toFloat() / (max - DURATION_SLIDER_MIN_VALUE)

private fun ratioToDurationYears(ratio: Float, max: Int): Int =
    (ratio * (max - DURATION_SLIDER_MIN_VALUE)).toInt() + DURATION_SLIDER_MIN_VALUE