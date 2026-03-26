package com.teils.feature.loan.details.presentation.screens.loandetails.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.teils.common.loans.utils.loan.LoanModel
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.core.uikit.presentation.utils.color.toColor
import com.teils.feature.loan.details.R

@Composable
internal fun LoanDetailsToolbarView(
    loan: LoanModel?,
    scrollAnimationProgress: Float,
    navigateBack: () -> Unit,
) {
    Box(
        Modifier
            .fillMaxWidth()
            .zIndex(1f)
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(MaterialTheme.colorScheme.surface.copy(scrollAnimationProgress))
            .background(
                loan?.colorHex?.toColor()?.copy(scrollAnimationProgress * 0.3f) ?: Color.Transparent
            )
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow_left),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopStart)
                .clip(CircleShape)
                .clickable(onClick = navigateBack)
                .size(32.dp),
            tint = MaterialTheme.colorScheme.onBackground
        )

        loan?.let {
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .alpha(scrollAnimationProgress)
                    .padding(horizontal = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                ProdUiText(
                    text = loan.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                )

                Spacer(Modifier.height(2.dp))

                ProdUiText(
                    text = stringResource(
                        R.string.loan_details_screen_interests_rate,
                        loan.interestRate
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                )
            }
        }
    }
}