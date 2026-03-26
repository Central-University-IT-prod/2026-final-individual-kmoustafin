package com.teils.feature.order.form.presentation.screens.orderform.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.order.form.presentation.screens.orderform.ui.OrderFormScreenTabs

@Composable
internal fun OrderFormPageSelectorView(
    tabs: List<OrderFormScreenTabs>,
    selectedIndex: Int,
    onSelect: (index: Int) -> Unit,
) {
    val selectorState = rememberLazyListState()

    LaunchedEffect(selectedIndex) {
        selectorState.animateScrollToItem(selectedIndex)
    }

    LazyRow(
        state = selectorState,
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        itemsIndexed(tabs) { index, page ->
            OrderFormPageSelectorItem(
                page = page,
                selected = index == selectedIndex,
                onClick = { onSelect(index) }
            )
        }
    }
}

@Composable
private fun OrderFormPageSelectorItem(
    page: OrderFormScreenTabs,
    selected: Boolean,
    onClick: () -> Unit,
) {
    ProdUiText(
        text = stringResource(page.nameRes),
        style = MaterialTheme.typography.titleSmall,
        modifier = Modifier
            .clip(CircleShape)
            .background(
                if (selected) MaterialTheme.colorScheme.onSurface
                else MaterialTheme.colorScheme.surface,
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        color = if (selected) MaterialTheme.colorScheme.surface
        else MaterialTheme.colorScheme.onSurface,
    )
}