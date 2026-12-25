package com.liqiang.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// PSD §4.2：Display 用 Plus Jakarta Sans，Body 用 Manrope。
// 注意：两款字体均无中文字形，中文渲染需回退 Noto Sans SC → 系统字体（骨架阶段先用 FontFamily.Default 占位）。
private val jakartaSans = FontFamily.Default
private val manrope = FontFamily.Default

val LiqiangTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = jakartaSans,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 40.sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = jakartaSans,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = jakartaSans,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = manrope,
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = manrope,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = manrope,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = manrope,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
    ),
)
