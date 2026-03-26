package com.teils.core.uikit.presentation.utils.color

import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt

/** Расширение, которое переводит hex-строку в [androidx.compose.ui.graphics.Color]*/
fun String.toColor() = Color(this.toColorInt())