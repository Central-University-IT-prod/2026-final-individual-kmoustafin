package com.teils.core.vibration.presentation

import android.os.Vibrator

/**
 * # ProdVibrator
 *
 * Скрывает в себе работу с системным [Vibrator].
 * Через класс можно вызвать один из типов вибрации [ProdVibratorMode].
 */
interface ProdVibrator {
    fun vibrate(mode: ProdVibratorMode)
}