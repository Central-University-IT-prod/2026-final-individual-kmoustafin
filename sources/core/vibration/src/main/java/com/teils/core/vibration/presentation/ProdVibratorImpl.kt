package com.teils.core.vibration.presentation

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

internal class ProdVibratorImpl @Inject constructor(
    @ApplicationContext context: Context
) : ProdVibrator {

    private val vibrator = context.getSystemService(Vibrator::class.java)

    override fun vibrate(mode: ProdVibratorMode) {
        mode.vibrationEffect?.let { vibrator?.vibrate(it) }
    }

    private val ProdVibratorMode.vibrationEffect
        get() = when (this) {
            ProdVibratorMode.LIGHT_CLICK -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                VibrationEffect.createPredefined(
                    VibrationEffect.EFFECT_TICK
                )
            } else null

            ProdVibratorMode.MEDIUM_CLICK -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                VibrationEffect.createPredefined(
                    VibrationEffect.EFFECT_CLICK
                )
            } else null

            ProdVibratorMode.HEAVY_CLICK -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                VibrationEffect.createPredefined(
                    VibrationEffect.EFFECT_HEAVY_CLICK
                )
            } else null

            ProdVibratorMode.DOUBLE_CLICK -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                VibrationEffect.createPredefined(
                    VibrationEffect.EFFECT_DOUBLE_CLICK
                )
            } else null

            ProdVibratorMode.SHORT_VIBRATION -> VibrationEffect.createOneShot(
                300,
                VibrationEffect.DEFAULT_AMPLITUDE
            )

            ProdVibratorMode.MEDIUM_VIBRATION -> VibrationEffect.createOneShot(
                600,
                VibrationEffect.DEFAULT_AMPLITUDE
            )

            ProdVibratorMode.LONG_VIBRATION -> VibrationEffect.createOneShot(
                1000,
                VibrationEffect.DEFAULT_AMPLITUDE
            )
        }
}