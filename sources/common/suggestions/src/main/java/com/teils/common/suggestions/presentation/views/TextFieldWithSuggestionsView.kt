package com.teils.common.suggestions.presentation.views

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.teils.common.suggestions.utils.suggestion.SuggestionsType
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextField
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldType
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldValue
import com.teils.core.uikit.presentation.text.ProdUiText

@Composable
internal fun TextFieldWithSuggestionsView(
    value: ProdUiTextFieldValue,
    onValueChange: (ProdUiTextFieldValue) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    type: ProdUiTextFieldType = ProdUiTextFieldType.Default,
    suggestionsType: SuggestionsType,
    shape: Shape = RoundedCornerShape(20.dp),
    trailingView: @Composable () -> Unit = {},
    viewModel: TextFieldWithSuggestionsViewModel =
        hiltViewModel<TextFieldWithSuggestionsViewModel, TextFieldWithSuggestionsViewModel.Factory>(
            key = suggestionsType.name,
            creationCallback = { it.create(suggestionsType) },
        ),
) {
    val suggestions by viewModel.suggestions.collectAsStateWithLifecycle()

    var focused by remember { mutableStateOf(false) }

    Column(
        modifier
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .animateContentSize(),
    ) {
        ProdUiTextField(
            value = value,
            onValueChange = {
                onValueChange(it)
                viewModel.updateQuery(it.text)
            },
            placeholder = placeholder,
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { focused = it.isFocused },
            type = type,
            shape = shape,
            trailingView = trailingView,
        )

        if (focused && suggestions.isNotEmpty()) {
            SuggestionsList(
                suggestions = suggestions,
                onSuggestionClick = {
                    viewModel.clearSuggestions()
                    onValueChange(ProdUiTextFieldValue(it))
                }
            )
        }
    }
}

@Composable
private fun SuggestionsList(suggestions: List<String>, onSuggestionClick: (String) -> Unit) {
    LazyColumn(
        Modifier
            .fillMaxWidth()
            .heightIn(max = 140.dp)
    ) {
        items(suggestions) { suggestion ->
            ProdUiText(
                text = suggestion,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSuggestionClick(suggestion) }
                    .padding(16.dp),
            )
        }
    }
}