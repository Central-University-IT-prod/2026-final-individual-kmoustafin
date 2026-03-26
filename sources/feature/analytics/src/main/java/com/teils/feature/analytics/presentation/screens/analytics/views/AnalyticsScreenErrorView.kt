package com.teils.feature.analytics.presentation.screens.analytics.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.buttons.ProdUiButton
import com.teils.core.uikit.presentation.buttons.ProdUiButtonSize
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.analytics.R

@Composable
internal fun AnalyticsScreenErrorView(onRepeatClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ProdUiText(
            text = stringResource(R.string.analytics_screen_loading_error_title),
            style = MaterialTheme.typography.titleMedium,
        )

        Spacer(Modifier.height(8.dp))

        ProdUiText(
            text = stringResource(R.string.analytics_screen_loading_error_description),
            style = MaterialTheme.typography.bodySmall,
        )

        Spacer(Modifier.height(24.dp))

        ProdUiButton(
            text = stringResource(R.string.analytics_screen_loading_error_button_text),
            onClick = onRepeatClick,
            size = ProdUiButtonSize.Small,
            containerColor = MaterialTheme.colorScheme.onSurface,
            contentColor = MaterialTheme.colorScheme.surface,
            textStyle = MaterialTheme.typography.bodySmall,
        )
    }
}