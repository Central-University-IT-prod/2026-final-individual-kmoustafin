package com.teils.core.network.utils.loading

/**
 * # LoadingState
 *
 * Общий компонент для работы с загрузкой из сети.
 *
 * По дизайн системе, в приложении все продолжительные процессы должны быть обработаны
 * и показаны пользователю. Так, работа с сетью требует прозрачного стриминга статуса загрузки.
 */
sealed interface LoadingState<out T> {
    object None : LoadingState<Nothing>
    object Loading : LoadingState<Nothing>
    data class Loaded<T>(val data: T) : LoadingState<T>
    object Error : LoadingState<Nothing>
}