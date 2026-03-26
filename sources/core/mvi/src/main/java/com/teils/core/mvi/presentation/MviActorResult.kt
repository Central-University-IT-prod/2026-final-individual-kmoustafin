package com.teils.core.mvi.presentation

/**
 * # MviActorResult
 *
 * Базовый компонент библиотеки ProdMVI.
 *
 * Модель, возвращаемая [MviActor] после выполнения [MviCommand].
 *
 * Содержит в себе [MviEvent] и [MviEffect].
 */
data class MviActorResult<E : MviEvent, F : MviEffect>(
    val events: List<E> = emptyList(),
    val effects: List<F> = emptyList(),
)