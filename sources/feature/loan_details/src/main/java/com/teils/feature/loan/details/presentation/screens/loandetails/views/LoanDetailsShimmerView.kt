package com.teils.feature.loan.details.presentation.screens.loandetails.views

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.modifiers.shimmer

internal fun LazyListScope.loanDetailsScreenShimmerView() {
    item {
        Spacer(
            Modifier
                .padding(top = 200.dp)
                .padding(horizontal = 16.dp)
                .width(200.dp)
                .height(40.dp)
                .clip(CircleShape)
                .shimmer()
        )

        Spacer(
            Modifier
                .padding(top = 16.dp, bottom = 40.dp)
                .padding(horizontal = 16.dp)
                .width(140.dp)
                .height(28.dp)
                .clip(CircleShape)
                .shimmer()
        )
    }

    item { LoanDetailsScreenBaseShimmerView(120.dp) }

    item { LoanDetailsScreenBaseShimmerView(120.dp) }

    item { LoanDetailsScreenBaseShimmerView(160.dp) }

    item { LoanDetailsScreenBaseShimmerView(400.dp) }
}

@Composable
private fun LoanDetailsScreenBaseShimmerView(height: Dp) {
    Spacer(
        Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(32.dp))
            .shimmer()
    )
}