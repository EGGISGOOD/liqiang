package com.liqiang.core.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// PSD §2.1 色彩令牌 —— 业务代码禁止硬编码色值，一律经 LiqiangTheme 引用
val LiqiangPrimary = Color(0xFFFF1F7A)   // Primary 主色
val LiqiangSecondary = Color(0xFFF2C40D) // Secondary 次要色（仅营销点缀）
val LiqiangNeutral = Color(0xFF0F172A)   // Neutral 中性色（主文字/标题）
val LiqiangAccent = Color(0xFFFF69B4)    // Accent 强调色（浅粉高亮/标签背景）

// 背景：浅粉白渐变（启动页、个人中心顶部，见 PSD 3.2 / 4.19）
val LiqiangBackgroundStart = Color(0xFFFFF5F8)
val LiqiangBackgroundEnd = Color(0xFFFFFFFF)

val LiqiangLightColorScheme = lightColorScheme(
    primary = LiqiangPrimary,
    onPrimary = Color.White,
    secondary = LiqiangSecondary,
    onSecondary = LiqiangNeutral,
    tertiary = LiqiangAccent,
    onTertiary = Color.White,
    background = LiqiangBackgroundEnd,
    onBackground = LiqiangNeutral,
    surface = Color.White,
    onSurface = LiqiangNeutral,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF64748B),
    outline = Color(0xFFE2E8F0),
    error = Color(0xFFEF4444),
)
