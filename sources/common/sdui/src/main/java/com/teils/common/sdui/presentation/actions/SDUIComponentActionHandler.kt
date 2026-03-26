package com.teils.common.sdui.presentation.actions

import android.content.Intent
import androidx.core.net.toUri
import com.yandex.div.core.DivActionHandler
import com.yandex.div.core.DivViewFacade
import com.yandex.div.json.expressions.ExpressionResolver
import com.yandex.div2.DivAction

/** Обработчик событий, получаемых из компонента */
internal class SDUIComponentActionHandler : DivActionHandler() {

    companion object {
        private const val ACTIONS_APP_URI_SCHEME = "app"
        private const val SHARE_CONFIG_PLAIN_TEXT = "text/plain"
    }

    override fun handleAction(
        action: DivAction,
        view: DivViewFacade,
        resolver: ExpressionResolver
    ): Boolean {
        if (super.handleAction(action, view, resolver)) return true

        val uri = action.url?.evaluate(resolver) ?: return false

        if (uri.scheme != ACTIONS_APP_URI_SCHEME) return false
        val actionType = SDUIComponentAction.fromHost(uri.host) ?: return false
        val queryParam = uri.getQueryParameter(actionType.queryParam) ?: return false

        when (actionType) {
            SDUIComponentAction.SHARE -> {
                val intent = Intent.createChooser(
                    Intent(Intent.ACTION_SEND).apply {
                        type = SHARE_CONFIG_PLAIN_TEXT
                        putExtra(
                            Intent.EXTRA_TEXT,
                            queryParam,
                        )
                    },
                    null,
                )

                view.view.context.startActivity(intent)
            }

            SDUIComponentAction.OPEN_LINK -> {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    queryParam.toUri(),
                )

                view.view.context.startActivity(intent)
            }
        }

        return true
    }
}