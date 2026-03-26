package com.teils.feature.loan.details.presentation.screens.loandetails.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.loan.details.R

@Composable
internal fun LoanDetailsHeaderView(
    loan: LoanModel,
    scrollAnimationProgress: Float,
) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(300.dp)
            .alpha(1f - scrollAnimationProgress)
    ) {
        Image(
            painter = painterResource(loan.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .height(260.dp),
        )

        Column(
            Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            ProdUiText(
                text = loan.name,
                style = MaterialTheme.typography.displaySmall,
            )

            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = stringResource(
                    R.string.loan_details_screen_interests_rate,
                    loan.interestRate
                ),
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}