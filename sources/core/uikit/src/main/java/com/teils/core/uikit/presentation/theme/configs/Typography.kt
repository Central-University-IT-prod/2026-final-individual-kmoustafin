package com.teils.core.uikit.presentation.theme.configs

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.teils.core.uikit.R

internal val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.SemiBold,
        fontSize = 40.sp,
    ),
    displayMedium = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.SemiBold,
        fontSize = 36.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily(Font(R.font.tiktok_sans)),
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
    ),
)