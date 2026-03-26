package com.teils.feature.order.form.presentation.screens.orderform.ui.views

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.buttons.ProdUiButton
import com.teils.core.uikit.presentation.buttons.ProdUiButtonSize
import com.teils.core.uikit.presentation.modifiers.shimmer
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.order.form.R
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState

@Composable
internal fun OrderFormHeaderView(
    state: OrderFormScreenState,
    navigateBack: () -> Unit,
    continueButtonClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Icon(
                painter = painterResource(R.drawable.arrow_left),
                contentDescription = null,
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable(onClick = navigateBack)
                    .size(32.dp),
                tint = MaterialTheme.colorScheme.onBackground,
            )

            ProdUiButton(
                text = stringResource(R.string.order_form_screen_continue_button),
                onClick = continueButtonClick,
                size = ProdUiButtonSize.Small,
                containerColor = MaterialTheme.colorScheme.onBackground,
                contentColor = MaterialTheme.colorScheme.background,
            )
        }

        Spacer(Modifier.height(16.dp))

        state.loan?.let {
            ProdUiText(
                text = it.name,
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.fillMaxWidth()
            )
        } ?: Spacer(
            Modifier
                .size(240.dp, 40.dp)
                .clip(CircleShape)
                .shimmer()
        )

        ProdUiText(
            text = stringResource(R.string.order_form_screen_title),
            style = MaterialTheme.typography.bodySmall,
        )

        AnimatedVisibility(state.showUncompletedFieldsError) {
            Column {
                Spacer(Modifier.height(16.dp))

                ProdUiText(
                    text = stringResource(R.string.order_form_screen_uncompleted_error),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}