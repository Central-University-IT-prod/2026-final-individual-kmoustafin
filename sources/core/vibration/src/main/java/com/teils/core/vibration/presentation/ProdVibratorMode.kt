package com.teils.core.vibration.presentation

/**
 * # ProdVibratorMode
 *
 * Enum всех режимов вибрации для [ProdVibrator].
 *
 * **Типы вибрации:**
 * 1. LIGHT_CLICK - слабый Haptic-толчек
 * 2. MEDIUM_CLICK - средний Haptic-толчек
 * 3. HEAVY_CLICK - сильный Haptic-толчек
 * 3. DOUBLE_CLICK - двойной Haptic-толчек
 * 4. SHORT_VIBRATION - короткая вибрация
 * 5. MEDIUM_VIBRATION - средняя вибрация
 * 6. LONG_VIBRATION - длинная вибрация
 */
enum class ProdVibratorMode {
    LIGHT_CLICK,
    MEDIUM_CLICK,
    HEAVY_CLICK,
    DOUBLE_CLICK,
    SHORT_VIBRATION,
    MEDIUM_VIBRATION,
    LONG_VIBRATION,
}