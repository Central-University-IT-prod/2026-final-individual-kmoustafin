package com.teils.feature.loan.details.presentation.screens.loandetails.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.core.money.utils.money.MoneyAmount
import com.teils.core.money.utils.money.toFormattedString
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.loan.details.R

private const val LOAN_MAXIMUM_AMOUNT_MODULUS = 1_000_000

@Composable
internal fun LoanPrimaryInfoRowView(loan: LoanModel) {
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        loan.maximumAmount?.let { MaxAmountView(it) }

        loan.maximumDurationYears?.let { DurationView(it) }
    }
}

@Composable
private fun RowScope.MaxAmountView(maxAmount: MoneyAmount) {
    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        ProdUiText(
            text = stringResource(
                R.string.loan_details_screen_amount_millions,
                maxAmount.value
                    .divide(LOAN_MAXIMUM_AMOUNT_MODULUS.toBigDecimal())
                    .toFormattedString(),
            ),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 12.dp, vertical = 4.dp),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
        )

        Spacer(Modifier.height(16.dp))

        ProdUiText(
            text = stringResource(R.string.loan_details_screen_maximum_amount),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground,
        )
    }
}

@Composable
private fun RowScope.DurationView(maximumDurationYears: Int) {
    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        ProdUiText(
            text = pluralStringResource(
                R.plurals.loan_details_screen_max_duration_text,
                maximumDurationYears,
                maximumDurationYears
            ),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )

        Spacer(Modifier.height(8.dp))

        ProdUiText(
            text = stringResource(R.string.loan_details_screen_max_duration_title),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground,
        )
    }
}