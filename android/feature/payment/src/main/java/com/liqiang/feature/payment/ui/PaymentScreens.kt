package com.liqiang.feature.payment.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/** 收银台（P0）：支付方式单选（支付宝/微信）→ 拉起 SDK。骨架占位，M2 支付资质下来后实现。 */
@Composable
fun CashierScreen(
    orderId: String,
    modifier: Modifier = Modifier,
) {
    PaymentPlaceholder(title = "收银台", subtitle = "orderId=$orderId")
}

/**
 * 支付结果页（P0）：成功 / 处理中 / 失败三态；
 * 结果以服务端为准（SDK 回调 + 轮询，技术方案 §6.6）。骨架占位，M2。
 */
@Composable
fun PaymentResultScreen(
    orderId: String,
    modifier: Modifier = Modifier,
) {
    PaymentPlaceholder(title = "支付结果", subtitle = "orderId=$orderId")
}

@Composable
private fun PaymentPlaceholder(title: String, subtitle: String = "") {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = if (subtitle.isBlank()) title else "$title\n（骨架占位：$subtitle）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
