package com.teils.common.ai.presentation.views.aiwidget.views

import androidx.compose.foundation.background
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.common.ai.R
import com.teils.core.uikit.presentation.text.ProdUiText

@Composable
internal fun AiWidgetContentView(aiResponse: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
    ) {
        AiWidgetContentBadgeView()

        Spacer(Modifier.height(16.dp))

        ProdUiText(aiResponse)

        Spacer(Modifier.height(16.dp))

        ProdUiText(
            text = stringResource(R.string.ai_widget_content_not_invest_recommendation),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun AiWidgetContentBadgeView() {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(0.8f))
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.artificial_intelligence),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.primary,
        )

        Spacer(Modifier.width(8.dp))

        ProdUiText(
            text = stringResource(R.string.ai_widget_content_ai_badge),
            color = MaterialTheme.colorScheme.primary,
        )
    }
}