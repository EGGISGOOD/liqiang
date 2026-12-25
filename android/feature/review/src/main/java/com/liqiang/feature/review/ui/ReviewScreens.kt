package com.liqiang.feature.review.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * 发表评价页（PSD 4.15）：三维度五星（描述相符/卖家态度/物流服务，粉色星标）
 * + 文字 + 图/视频上传 + 匿名开关。骨架占位，M3。
 */
@Composable
fun PostReviewScreen(
    orderId: String,
    modifier: Modifier = Modifier,
) {
    ReviewPlaceholder(title = "发表评价", subtitle = "orderId=$orderId")
}

/** 评价成功反馈页（PSD 4.16）：大粉勾 + 返回首页/查看评价 + 猜你喜欢。骨架占位，M3。 */
@Composable
fun ReviewSuccessScreen(
    orderId: String,
    modifier: Modifier = Modifier,
) {
    ReviewPlaceholder(title = "评价成功", subtitle = "orderId=$orderId")
}

@Composable
private fun ReviewPlaceholder(title: String, subtitle: String = "") {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = if (subtitle.isBlank()) title else "$title\n（骨架占位：$subtitle）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
