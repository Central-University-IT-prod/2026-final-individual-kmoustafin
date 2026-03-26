package com.teils.core.mvi.presentation

/**
 * # MviReducer
 *
 * Базовый компонент библиотеки ProdMVI.
 *
 * Интерфейс, реализующий компонент Reducer в MVI архитектуре.
 * Отвечает за изменения, вносимые в [MviState].
 *
 * > ⚠️ Реализацию [MviReducer] необходимо передать в конструктор [MviViewModel].
 */
interface MviReducer<S : MviState, E : MviEvent> {
    fun reduce(state: S, event: E): S
}