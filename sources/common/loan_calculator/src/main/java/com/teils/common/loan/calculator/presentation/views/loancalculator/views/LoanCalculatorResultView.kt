package com.teils.common.loan.calculator.presentation.views.loancalculator.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.teils.common.loan.calculator.R
import com.teils.common.loan.calculator.utils.loancalculator.LoanCalculatorResult
import com.teils.core.money.utils.money.toFormattedString
import com.teils.core.uikit.presentation.text.ProdUiText

@Composable
internal fun LoanCalculatorResultView(result: LoanCalculatorResult?) {
    result?.let {
        when (result) {
            is LoanCalculatorResult.AnnuityPayment -> AnnuityCalculatorResultView(result)
            is LoanCalculatorResult.DifferentiatedPayments ->
                DifferentiatedCalculatorResultView(result)
        }
    }
}

@Composable
private fun AnnuityCalculatorResultView(result: LoanCalculatorResult.AnnuityPayment) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ProdUiText(
            text = stringResource(R.string.annuity_loan_calculator_monthly_payment),
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
        )

        ProdUiText(
            text = result.monthlyPayment.toFormattedString(),
            style = MaterialTheme.typography.displayMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun DifferentiatedCalculatorResultView(
    result: LoanCalculatorResult.DifferentiatedPayments
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ProdUiText(
            text = stringResource(R.string.differentiated_loan_calculator_first_payment),
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
        )

        ProdUiText(
            text = result.firstPayment.toFormattedString(),
            style = MaterialTheme.typography.displayMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
        )

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalDivider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.3f),
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProdUiText(
            text = stringResource(R.string.differentiated_loan_calculator_last_payment),
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
        )

        ProdUiText(
            text = result.lastPayment.toFormattedString(),
            style = MaterialTheme.typography.displayMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}