package com.teils.common.sdui.presentation

import android.view.ContextThemeWrapper
import android.widget.FrameLayout
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.sdui.presentation.actions.SDUIComponentActionHandler
import com.yandex.div.DivDataTag
import com.yandex.div.core.Div2Context
import com.yandex.div.core.DivConfiguration
import com.yandex.div.core.expression.variables.DivVariableController
import com.yandex.div.core.view2.Div2View
import com.yandex.div.data.Variable
import com.yandex.div.glide.GlideDivImageLoader

private const val VARIABLE_THEME = "theme"
private const val VARIABLE_THEME_DARK = "dark"
private const val VARIABLE_THEME_LIGHT = "light"

@Composable
internal fun SDUIComponentView(
    componentId: String,
    shimmer: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SDUIComponentViewModel =
        hiltViewModel<SDUIComponentViewModel, SDUIComponentViewModel.Factory>(
            key = componentId,
            creationCallback = { it.create(componentId) },
        ),
) {
    val component by viewModel.component.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val isDarkTheme = isSystemInDarkTheme()

    val configuration = remember(context, isDarkTheme) {
        val variableController = DivVariableController().apply {
            putOrUpdate(
                Variable.StringVariable(
                    VARIABLE_THEME,
                    if (isDarkTheme) VARIABLE_THEME_DARK else VARIABLE_THEME_LIGHT,
                )
            )
        }

        DivConfiguration.Builder(GlideDivImageLoader(context))
            .divVariableController(variableController)
            .actionHandler(SDUIComponentActionHandler())
            .build()
    }

    component?.let { divData ->
        AndroidView(
            modifier = modifier,
            factory = { context ->
                val divContext = Div2Context(
                    baseContext = ContextThemeWrapper(context, null),
                    configuration = configuration,
                    lifecycleOwner = lifecycleOwner
                )

                Div2View(divContext).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.WRAP_CONTENT
                    )
                    setData(divData, DivDataTag(componentId))
                }
            },
            update = { divView -> divView.setData(divData, DivDataTag(componentId)) }
        )
    } ?: shimmer()
}