package com.teils.core.mvi.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

/**
 * # MviViewModel
 *
 * Абстрактный класс, скрывающий в себе логику работы с состоянием и эффектами на MVI экране.
 *
 * ## Предоставляет внешним пользователям:
 * - Поток [state], передающий актуальное состояние [MviState]
 * - Канал([Channel]) [effect], передающий возникающие [MviEffect]
 * - Метод [handle], обрабатывающий [MviCommand]
 *
 * @param initialState начальное состояние [MviState]
 */
abstract class MviViewModel<S : MviState, C : MviCommand, E : MviEvent, F : MviEffect>(
    initialState: S
) : ViewModel() {
    abstract val reducer: MviReducer<S, E>
    abstract val actor: MviActor<S, C, E, F>

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<S> = _state

    private val _effect = Channel<F>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun handle(command: C) {
        viewModelScope.launch {
            val result = actor.handleCommand(_state.value, command)
            result.events.forEach { reduce(it) }
            result.effects.forEach { _effect.send(it) }
        }
    }

    protected open fun reduce(event: E) {
        _state.value = reducer.reduce(_state.value, event)
    }
}