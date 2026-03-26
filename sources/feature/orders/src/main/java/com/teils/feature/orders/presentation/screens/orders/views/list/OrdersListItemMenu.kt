package com.teils.feature.orders.presentation.screens.orders.views.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.core.vibration.presentation.provider.LocalProdVibrator
import com.teils.feature.orders.R

@Composable
internal fun OrdersListItemMenu(onExportClick: () -> Unit, onDeleteClick: () -> Unit) {
    val mutableInteractionSource = remember { MutableInteractionSource() }

    val vibrator = LocalProdVibrator.current

    var menuExpanded by remember { mutableStateOf(false) }

    Box {
        Icon(
            painter = painterResource(R.drawable.more),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .size(20.dp)
                .clickable(
                    interactionSource = mutableInteractionSource,
                    indication = null,
                    onClick = { menuExpanded = true },
                ),
        )

        DropdownMenu(
            expanded = menuExpanded,
            onDismissRequest = { menuExpanded = false },
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            shape = RoundedCornerShape(16.dp),
        ) {
            ProdUiText(
                text = stringResource(R.string.orders_screen_export_title),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        menuExpanded = false
                        onExportClick()
                    }
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                textAlign = TextAlign.Center,
            )

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.2f),
            )

            ProdUiText(
                text = stringResource(R.string.orders_screen_delete_title),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        vibrator.vibrate(ProdVibratorMode.SHORT_VIBRATION)
                        menuExpanded = false
                        onDeleteClick()
                    }
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                textAlign = TextAlign.Center,
            )
        }
    }
}
