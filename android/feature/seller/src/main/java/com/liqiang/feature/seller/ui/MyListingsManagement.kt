package com.liqiang.feature.seller.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * 我发布的管理页（PSD 4.17）：卡片式管理 + 擦亮（boost）+ 调价入口。
 * 骨架占位，M3 实现。
 */
@Composable
fun MyListingsManagement(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = "我发布的\n（骨架占位：擦亮 / 降价）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
