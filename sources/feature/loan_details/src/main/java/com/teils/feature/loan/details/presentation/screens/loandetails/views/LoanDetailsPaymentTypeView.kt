package com.teils.feature.loan.details.presentation.screens.loandetails.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.loans.utils.loan.PaymentType
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.loan.details.R

@Composable
internal fun PaymentTypeView(
    paymentType: PaymentType,
    primaryColor: Color,
) {
    val (imageRes, titleRes, descriptionRes) = when (paymentType) {
        PaymentType.ANNUITY -> Triple(
            R.drawable.annuity,
            R.string.loan_details_screen_annuity_title,
            R.string.loan_details_screen_annuity_description
        )

        PaymentType.DIFFERENTIATED -> Triple(
            R.drawable.differentiated,
            R.string.loan_details_screen_differentiated_title,
            R.string.loan_details_screen_differentiated_description
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.surface),
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.FillBounds,
            alpha = 0.5f,
            colorFilter = ColorFilter.tint(primaryColor)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            ProdUiText(
                text = stringResource(titleRes),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = stringResource(descriptionRes),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
    }
}