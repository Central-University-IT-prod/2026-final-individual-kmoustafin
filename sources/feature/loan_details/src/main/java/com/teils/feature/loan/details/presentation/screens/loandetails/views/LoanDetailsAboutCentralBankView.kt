package com.teils.feature.loan.details.presentation.screens.loandetails.views

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.loan.details.R

private const val ABOUT_CB_LOANS_UNEXPANDED_TEXT_MAX_LINES = 3

@Composable
internal fun LoanDetailsAboutCentralBankView(
    expanded: Boolean,
    onToggle: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onToggle)
            .padding(horizontal = 24.dp)
            .animateContentSize(),
        verticalArrangement = Arrangement.Center,
    ) {
        Spacer(Modifier.height(24.dp))

        ProdUiText(
            text = stringResource(R.string.loan_details_screen_about_central_bank_credits_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(Modifier.height(8.dp))

        ProdUiText(
            text = stringResource(R.string.loan_details_screen_about_central_bank_credits_text),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = if (expanded) Int.MAX_VALUE else ABOUT_CB_LOANS_UNEXPANDED_TEXT_MAX_LINES,
            overflowEnabled = true,
        )

        Spacer(Modifier.height(24.dp))
    }
}