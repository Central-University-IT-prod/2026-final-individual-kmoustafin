package com.teils.feature.loans.presentation.screens.loans

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.loans.utils.loan.LoanType
import com.teils.common.sdui.SDUIComponentsLibrary
import com.teils.common.sdui.presentation.SDUIComponent
import com.teils.core.uikit.presentation.animations.ProdUiLottieAnimation
import com.teils.core.uikit.presentation.modifiers.shimmer
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.core.vibration.presentation.ProdVibratorMode
import com.teils.core.vibration.presentation.provider.LocalProdVibrator
import com.teils.feature.loans.R
import com.teils.feature.loans.presentation.screens.loans.views.LoanItemView

@Composable
internal fun LoansScreenView(
    navigateToLoanDetailsScreen: (LoanType) -> Unit,
    contentPadding: PaddingValues,
    viewModel: LoansScreenViewModel = hiltViewModel(),
) {
    val loans by viewModel.loans.collectAsStateWithLifecycle()

    val vibrator = LocalProdVibrator.current

    val interactionSource = remember { MutableInteractionSource() }
    val playLoanHubLogoAnimation = remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        userScrollEnabled = loans.isNotEmpty(),
    ) {
        item {
            Spacer(Modifier.statusBarsPadding())

            ProdUiLottieAnimation(
                rawRes = R.raw.lottie_loan_hub_logo,
                isPlaying = playLoanHubLogoAnimation.value,
                onAnimationCompleted = { playLoanHubLogoAnimation.value = false },
                modifier = Modifier
                    .padding(16.dp)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = {
                            vibrator.vibrate(ProdVibratorMode.HEAVY_CLICK)
                            playLoanHubLogoAnimation.value = true
                        },
                    )
                    .size(44.dp),
                tint = MaterialTheme.colorScheme.onBackground,
            )
        }

        item {
            SDUIComponent(
                componentId = SDUIComponentsLibrary.ACTIONS_CARD,
                shimmer = {
                    Spacer(
                        Modifier
                            .fillMaxWidth()
                            .height(128.dp)
                            .padding(horizontal = 16.dp)
                            .clip(RoundedCornerShape(32.dp))
                            .shimmer(),
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }

        item {
            ProdUiText(
                text = stringResource(R.string.loans_screen_list_title),
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier
                    .padding(top = 16.dp)
                    .padding(horizontal = 16.dp),
            )
        }

        items(loans) {
            LoanItemView(
                loan = it,
                onClick = { navigateToLoanDetailsScreen(it.type) }
            )
        }

        if (loans.isEmpty()) {
            items(5) {
                Spacer(
                    Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(32.dp))
                        .shimmer()
                )
            }
        }

        item { Spacer(Modifier.height(contentPadding.calculateBottomPadding())) }
    }
}