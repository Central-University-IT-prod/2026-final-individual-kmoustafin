package com.teils.core.uikit.presentation.inputs.textfield

/**
 * # ProdUiTextFieldType
 *
 * Тип поля ввода. Необходим для валидации и оформления.
 * За валидацию отвечают наследники класса Validator внутри uikit.
 *
 * ## Доступные типы:
 * - FullName - полное ФИО, без разделения
 * - SingleName - одно имя собственное
 * - PassportSeries - серия паспорта РФ (4 цифры)
 * - PassportNumber - номер паспорта РФ (6 цифр)
 * - PassportDivisionCode - код подразделения паспорта РФ (XXX-XXX)
 * - Date - дата в формате ДД.ММ.ГГГГ
 * - INN - ИНН физического лица (12 цифр)
 * - SNILS - СНИЛС (XXX-XXX-XXX YY)
 * - Email - электронная почта
 * - Phone - номер телефона в формате +7 (XXX) XXX-XX-XX
 * - Money - денежная сумма с указанием валюты
 * - Default - любой текст, без валидации
 */
sealed class ProdUiTextFieldType {
    object FullName : ProdUiTextFieldType()
    object SingleName : ProdUiTextFieldType()
    object PassportSeries : ProdUiTextFieldType()
    object PassportNumber : ProdUiTextFieldType()
    object PassportDivisionCode : ProdUiTextFieldType()
    object Date : ProdUiTextFieldType()
    object INN : ProdUiTextFieldType()
    object SNILS : ProdUiTextFieldType()
    object Email : ProdUiTextFieldType()
    object PostalCode : ProdUiTextFieldType()
    object Phone : ProdUiTextFieldType()
    object Money : ProdUiTextFieldType()
    object Default : ProdUiTextFieldType()
}