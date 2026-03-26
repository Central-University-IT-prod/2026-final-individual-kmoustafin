package com.teils.core.mvi.presentation

/**
 * # MviActor
 *
 * Базовый компонент библиотеки ProdMVI.
 *
 * Интерфейс, реализующий компонент Actor в MVI архитектуре. Отвечает за обработку [MviCommand]
 * и формирования рабора из [MviEvent] и [MviEffect] (объединены в [MviActorResult])
 *
 * > ⚠️ Реализацию [MviActor] необходимо передать в конструктор [MviViewModel].
 */
interface MviActor<S : MviState, C : MviCommand, E : MviEvent, F : MviEffect> {
    suspend fun handleCommand(state: S, command: C): MviActorResult<E, F>
}