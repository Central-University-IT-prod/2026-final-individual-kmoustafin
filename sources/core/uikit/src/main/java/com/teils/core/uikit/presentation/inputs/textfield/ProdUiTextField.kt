package com.teils.core.uikit.presentation.inputs.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.inputs.textfield.validators.DateValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.DefaultValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.DivisionCodeValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.EmailValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.FullNameValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.INNValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.MoneyValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.PassportNumberValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.PassportSeriesValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.PhoneNumberValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.PostalCodeValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.SNILSValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.SingleNameValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.Validator
import com.teils.core.uikit.presentation.text.ProdUiText

private const val PLACEHOLDER_MAX_LINES = 1

/**
 * # ProdUiTextField
 *
 * Компонент поля ввода в стиле ProdUi. Поддерживает валидацию и форматирование значений при вводе.
 *
 * @param value текущее введенное значение
 * @param onValueChange обработчик изменения значения
 * @param placeholder заголовок поля ввода
 * @param modifier модификатор Compose
 * @param type задает тип поля ввода, меняя формат клавиатуры и валидацию при вводе
 * @param shape форма компонента
 * @param trailingView Composable-лямбда для виджетов в правом конце поля ввода
 */
@Composable
fun ProdUiTextField(
    value: ProdUiTextFieldValue,
    onValueChange: (ProdUiTextFieldValue) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    type: ProdUiTextFieldType = ProdUiTextFieldType.Default,
    shape: Shape = RoundedCornerShape(20.dp),
    trailingView: @Composable () -> Unit = {},
) {
    TextField(
        value = TextFieldValue(
            value.text,
            TextRange(value.text.length)
        ),
        onValueChange = {
            val filteredValue = type.validator.filterInput(it.text)

            onValueChange(
                ProdUiTextFieldValue(
                    text = filteredValue,
                    error = !type.validator.validate(filteredValue),
                )
            )
        },
        placeholder = {
            ProdUiText(
                text = placeholder,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = PLACEHOLDER_MAX_LINES,
            )
        },
        trailingIcon = trailingView,
        colors = TextFieldDefaults.colors(
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            errorTextColor = MaterialTheme.colorScheme.onSurface,
            disabledTextColor = MaterialTheme.colorScheme.onSurface,
            cursorColor = MaterialTheme.colorScheme.primary,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            errorContainerColor = MaterialTheme.colorScheme.surface,
            disabledContainerColor = MaterialTheme.colorScheme.surface,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            errorPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
        singleLine = true,
        modifier = modifier
            .clip(shape)
            .background(MaterialTheme.colorScheme.surface)
            .then(
                if (value.error) {
                    Modifier.border(1.dp, MaterialTheme.colorScheme.error, shape)
                } else Modifier
            ),
        textStyle = MaterialTheme.typography.bodyMedium,
        shape = shape,
        keyboardOptions = KeyboardOptions.Default.copy(
            imeAction = ImeAction.Done,
            keyboardType = type.validator.keyboardType
        ),
    )
}


private val ProdUiTextFieldType.validator: Validator
    get() = when (this) {
        is ProdUiTextFieldType.FullName -> FullNameValidator
        is ProdUiTextFieldType.SingleName -> SingleNameValidator
        is ProdUiTextFieldType.PassportSeries -> PassportSeriesValidator
        is ProdUiTextFieldType.PassportNumber -> PassportNumberValidator
        is ProdUiTextFieldType.PassportDivisionCode -> DivisionCodeValidator
        is ProdUiTextFieldType.Date -> DateValidator
        is ProdUiTextFieldType.INN -> INNValidator
        is ProdUiTextFieldType.SNILS -> SNILSValidator
        is ProdUiTextFieldType.Email -> EmailValidator
        is ProdUiTextFieldType.Phone -> PhoneNumberValidator
        is ProdUiTextFieldType.PostalCode -> PostalCodeValidator
        is ProdUiTextFieldType.Money -> MoneyValidator
        is ProdUiTextFieldType.Default -> DefaultValidator
    }