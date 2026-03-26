package com.teils.feature.error.handling.presentation.screens.error

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.animations.ProdUiLottieAnimation
import com.teils.core.uikit.presentation.buttons.ProdUiButton
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.error.handling.R

@Composable
internal fun ErrorView(onTryAgainClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(32.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ProdUiLottieAnimation(
                rawRes = R.raw.lottie_portal,
                modifier = Modifier.size(260.dp),
                tint = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(Modifier.height(16.dp))

            ProdUiText(
                text = stringResource(R.string.error_handling_screen_title),
                style = MaterialTheme.typography.titleMedium,
            )
        }

        Spacer(Modifier.height(32.dp))

        ProdUiButton(
            text = stringResource(R.string.error_handling_screen_button_text),
            onClick = onTryAgainClick,
            containerColor = MaterialTheme.colorScheme.onBackground,
            contentColor = MaterialTheme.colorScheme.background,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}