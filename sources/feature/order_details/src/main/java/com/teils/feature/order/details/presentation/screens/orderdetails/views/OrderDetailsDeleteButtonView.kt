package com.teils.feature.order.details.presentation.screens.orderdetails.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.buttons.ProdUiButton
import com.teils.feature.order.details.R

@Composable
internal fun OrderDetailsDeleteButtonView(onClick: () -> Unit) {
    ProdUiButton(
        text = stringResource(R.string.order_details_delete),
        onClick = onClick,
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.error,
        modifier = Modifier
            .navigationBarsPadding()
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
    )
}