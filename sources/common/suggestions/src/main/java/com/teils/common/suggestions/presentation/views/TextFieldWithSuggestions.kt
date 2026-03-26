package com.teils.common.suggestions.presentation.views

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.teils.common.suggestions.utils.suggestion.SuggestionsType
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldType
import com.teils.core.uikit.presentation.inputs.textfield.ProdUiTextFieldValue

/**
 * # TextFieldWithSuggestions
 *
 * Компонент поля ввода, который добавляет подсказки под полем из https://dadata.ru/api/suggest/
 *
 * @param value текущее введенное значение
 * @param onValueChange обработчик изменения значения
 * @param placeholder заголовок поля ввода
 * @param modifier модификатор Compose
 * @param type задает тип поля ввода, меняя формат клавиатуры и валидацию при вводе
 * @param suggestionsType указывает на нужный тип подсказок
 * @param shape форма компонента
 * @param trailingView Composable-лямбда для виджетов в правом конце поля ввода
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextFieldWithSuggestions(
    value: ProdUiTextFieldValue,
    onValueChange: (ProdUiTextFieldValue) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    type: ProdUiTextFieldType = ProdUiTextFieldType.Default,
    suggestionsType: SuggestionsType,
    shape: Shape = RoundedCornerShape(20.dp),
    trailingView: @Composable () -> Unit = {},
) {
    TextFieldWithSuggestionsView(
        value,
        onValueChange,
        placeholder,
        modifier,
        type,
        suggestionsType,
        shape,
        trailingView,
    )
}