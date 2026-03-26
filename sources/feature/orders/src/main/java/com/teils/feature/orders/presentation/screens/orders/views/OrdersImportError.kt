package com.teils.feature.orders.presentation.screens.orders.views

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.orders.R
import com.teils.feature.orders.utils.orderimport.OrderImportError

@Composable
internal fun OrdersImportError(
    showOrderImportError: Boolean,
    orderImportError: OrderImportError?,
    hideImportError: () -> Unit,
) {
    AnimatedVisibility(showOrderImportError) {
        Column {
            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
                    .clip(CircleShape)
                    .background(
                        colorResource(
                            if (orderImportError == OrderImportError.ALREADY_EXISTS)
                                R.color.orders_screen_import_warning
                            else R.color.orders_screen_import_error
                        ).copy(0.2f)
                    )
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ProdUiText(
                    text = stringResource(
                        if (orderImportError == OrderImportError.ALREADY_EXISTS)
                            R.string.orders_screen_import_error_already_exists
                        else R.string.orders_screen_import_error_wrong_file
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(Modifier.width(16.dp))

                Icon(
                    painter = painterResource(R.drawable.cross),
                    contentDescription = null,
                    modifier = Modifier
                        .size(20.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = hideImportError,
                        )
                )
            }
        }
    }
}