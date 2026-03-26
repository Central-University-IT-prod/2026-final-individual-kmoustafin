package com.teils.common.orders.presentation.views.orderexportbottomsheet.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.orders.R
import com.teils.core.uikit.presentation.animations.ProdUiLottieAnimation
import com.teils.core.uikit.presentation.text.ProdUiText

@Composable
internal fun OrderExportBottomSheetSuccessView() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp)
            .padding(bottom = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ProdUiLottieAnimation(
            rawRes = R.raw.lottie_success,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.onSurface,
        )

        Spacer(Modifier.height(16.dp))

        ProdUiText(
            text = stringResource(R.string.order_export_bottom_sheet_success),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}