package com.teils.common.ai.presentation.views.aiwidget

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.ai.presentation.views.aiwidget.views.AiWidgetContentView
import com.teils.common.ai.presentation.views.aiwidget.views.AiWidgetErrorView
import com.teils.common.ai.presentation.views.aiwidget.views.AiWidgetLoadingView
import com.teils.common.ai.presentation.views.aiwidget.views.AiWidgetNotInitializedView
import com.teils.common.ai.utils.aiwidget.AiWidgetMode
import com.teils.core.network.utils.loading.LoadingState

private const val AI_WIDGET_BACKGROUND_COLOR_ANIMATION_DURATION = 2000
private const val AI_WIDGET_SIZE_ANIMATION_DURATION = 600

@Composable
internal fun AiWidgetView(
    mode: AiWidgetMode,
    modifier: Modifier = Modifier,
    viewModel: AiWidgetViewModel = hiltViewModel<AiWidgetViewModel, AiWidgetViewModel.Factory>(
        key = mode.toString(),
        creationCallback = { it.create(mode) },
    ),
) {
    val aiResponse = viewModel.aiResponse.collectAsStateWithLifecycle()

    val accentColor by animateColorAsState(
        targetValue = when (aiResponse.value) {
            LoadingState.None -> Color.Transparent
            LoadingState.Loading -> MaterialTheme.colorScheme.primary.copy(0.3f)
            LoadingState.Error -> MaterialTheme.colorScheme.error.copy(0.5f)
            is LoadingState.Loaded -> MaterialTheme.colorScheme.primary.copy(0.5f)
        },
        animationSpec = tween(AI_WIDGET_BACKGROUND_COLOR_ANIMATION_DURATION),
    )

    Box(
        modifier
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.surface)
            .background(Brush.verticalGradient(listOf(accentColor, Color.Transparent)))
            .animateContentSize(tween(AI_WIDGET_SIZE_ANIMATION_DURATION))
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.onSurface.copy(0.1f),
                shape = RoundedCornerShape(32.dp)
            ),
    ) {
        when (val fixedAiResponse = aiResponse.value) {
            LoadingState.None -> AiWidgetNotInitializedView(viewModel::askAi)
            LoadingState.Loading -> AiWidgetLoadingView()
            LoadingState.Error -> AiWidgetErrorView(viewModel::askAi)
            is LoadingState.Loaded -> AiWidgetContentView(fixedAiResponse.data)
        }
    }
}