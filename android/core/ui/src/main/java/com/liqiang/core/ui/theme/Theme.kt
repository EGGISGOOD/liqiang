package com.liqiang.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * 设计令牌中超出 Material ColorScheme 的部分（PSD 2.1）：
 * 强调色、渐变背景、图片占位色。深色模式为 P3 事项（技术方案 §4.1），
 * 令牌结构先按可扩展方式建模。
 */
@Immutable
data class LiqiangExtraColors(
    val accent: Color = LiqiangAccent,
    val gradientStart: Color = LiqiangBackgroundStart,
    val gradientEnd: Color = LiqiangBackgroundEnd,
    val imagePlaceholder: Color = Color(0xFFF1F5F9),
)

val LocalLiqiangExtraColors = staticCompositionLocalOf { LiqiangExtraColors() }

@Composable
fun LiqiangTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), // P3：深色方案接入点，当前始终返回浅色
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalLiqiangExtraColors provides LiqiangExtraColors(),
    ) {
        MaterialTheme(
            colorScheme = LiqiangLightColorScheme,
            typography = LiqiangTypography,
            content = content,
        )
    }
}

object LiqiangTheme {
    val colorScheme: ColorScheme
        @Composable get() = MaterialTheme.colorScheme

    val extraColors: LiqiangExtraColors
        @Composable get() = LocalLiqiangExtraColors.current
}
