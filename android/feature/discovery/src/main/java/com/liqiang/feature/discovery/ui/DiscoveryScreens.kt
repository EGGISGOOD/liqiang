package com.liqiang.feature.discovery.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * 搜索结果页（PSD 4.3）：关键词回填 + 综合/最新/价格筛选工具条。
 * 骨架占位，M2 实现。
 */
@Composable
fun SearchResultScreen(
    query: String,
    onListingClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderContent(title = "搜索结果", subtitle = "关键词：$query")
}

/**
 * 会玩 / 鱼塘页（PSD 4.4）：兴趣社区 + 附近圈子（LBS）。
 * 骨架占位，M2 实现。
 */
@Composable
fun FishPondScreen(modifier: Modifier = Modifier) {
    PlaceholderContent(title = "会玩 / 鱼塘", subtitle = "兴趣社区 · 附近圈子")
}

/**
 * 商品详情页（P0，PSD 6.2 缺口补齐，设计稿定稿后对照实现）：
 * 实拍图轮播 + 价格/成色 + 卖家芝麻信用 + 底部"想要 / 立即购买"操作栏。
 */
@Composable
fun ProductDetailScreen(
    listingId: String,
    modifier: Modifier = Modifier,
) {
    PlaceholderContent(title = "商品详情", subtitle = "listingId=$listingId")
}

@Composable
internal fun PlaceholderContent(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = "$title\n（骨架占位：$subtitle）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
