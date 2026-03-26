package com.teils.core.uikit.presentation.inputs.textfield

/**
 * # ProdUiTextFieldValue
 *
 * @param text строка, отображающаяся в поле вводе
 * @param error содержит ли строка ошибку
 */
data class ProdUiTextFieldValue(
    val text: String = "",
    val error: Boolean = false,
)