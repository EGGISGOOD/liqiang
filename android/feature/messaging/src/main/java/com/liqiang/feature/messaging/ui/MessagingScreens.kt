package com.liqiang.feature.messaging.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * 消息中心（PSD 4.8）：系统消息/活动/点赞/新增粉丝分类图标 + 会话列表
 * （头像、摘要、时间、商品缩略图）。骨架占位，M3 实现。
 */
@Composable
fun MessageCenterScreen(
    onChatClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    MessagingPlaceholder(title = "消息中心")
}

/**
 * 聊天详情（PSD 4.9）：商品悬浮卡片 + 文字/语音/表情/图片 + 快捷回复，
 * 发送方气泡粉红（品牌一致性）。骨架占位，M3 实现 WebSocket 链路。
 */
@Composable
fun ChatDetailScreen(
    peerId: String,
    modifier: Modifier = Modifier,
) {
    MessagingPlaceholder(title = "聊天详情", subtitle = "peerId=$peerId")
}

@Composable
private fun MessagingPlaceholder(title: String, subtitle: String = "") {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = if (subtitle.isBlank()) title else "$title\n（骨架占位：$subtitle）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
