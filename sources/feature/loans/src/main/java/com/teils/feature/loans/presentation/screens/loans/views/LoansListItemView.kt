package com.teils.feature.loans.presentation.screens.loans.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.core.money.utils.money.toFormattedString
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.loans.R

@Composable
internal fun LoanItemView(loan: LoanModel, onClick: () -> Unit) {
    Box(
        Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .clickable(onClick = onClick)
            .background(MaterialTheme.colorScheme.surface)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.onSurface.copy(0.1f),
                shape = RoundedCornerShape(32.dp)
            ),
    ) {
        Image(
            painter = painterResource(loan.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .heightIn(180.dp)
                .padding(bottom = 24.dp),
            alignment = Alignment.BottomStart
        )

        Column(
            Modifier
                .align(Alignment.BottomStart)
                .padding(24.dp),
        ) {
            ProdUiText(
                text = loan.name,
                style = MaterialTheme.typography.titleMedium,
            )

            loan.maximumAmount?.let { maximumAmount ->
                Spacer(Modifier.height(4.dp))

                ProdUiText(
                    text = stringResource(
                        R.string.loans_screen_maximum_amount,
                        maximumAmount.toFormattedString()
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        ProdUiText(
            text = stringResource(
                R.string.loans_screen_interests_rate_badge_text,
                loan.interestRate
            ),
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier
                .padding(24.dp)
                .align(Alignment.TopStart)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.onSurface.copy(0.9f))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            color = MaterialTheme.colorScheme.background,
        )
    }
}