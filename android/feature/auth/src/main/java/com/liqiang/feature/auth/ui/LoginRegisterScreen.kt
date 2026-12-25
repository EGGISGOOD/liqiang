package com.liqiang.feature.auth.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * 登录/注册页（P0）：手机号 + 短信验证码，第三方微信/支付宝登录，
 * 协议弹窗（合规：同意前零初始化）。骨架占位，M2 实现。
 */
@Composable
fun LoginRegisterScreen(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = "登录 / 注册\n（骨架占位，M2 实现）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
