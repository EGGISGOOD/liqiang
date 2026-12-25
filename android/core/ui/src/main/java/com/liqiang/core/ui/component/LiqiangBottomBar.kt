package com.liqiang.core.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * 底部导航栏（PSD §2.3）：顺序 首页 / 会玩 /【发布】/ 消息 / 我的。
 * 中央"发布"为圆形凸起粉红实心按钮，全栏最强视觉权重；
 * 视觉占位由左侧两项 + 右侧两项构成，调用方按同样顺序传入 [tabs]。
 */
@Composable
fun LiqiangBottomBar(
    tabs: List<LiqiangBottomTab>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    onPublishClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    require(tabs.size == 4) { "底部导航固定为 4 个文字项 + 中央发布按钮（PSD §2.3）" }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shadowElevation = 8.dp,
        color = MaterialTheme.colorScheme.surface,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            tabs.take(2).forEachIndexed { index, tab ->
                BottomBarItem(
                    tab = tab,
                    selected = selectedTabIndex == index,
                    onClick = { onTabSelected(index) },
                    modifier = Modifier.weight(1f),
                )
            }
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    onClick = onPublishClick,
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary,
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .size(52.dp)
                        .offset(y = (-10).dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "发布",
                            tint = Color.White,
                        )
                    }
                }
            }
            tabs.drop(2).forEachIndexed { index, tab ->
                BottomBarItem(
                    tab = tab,
                    selected = selectedTabIndex == index + 2,
                    onClick = { onTabSelected(index + 2) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

data class LiqiangBottomTab(
    val label: String,
    val icon: ImageVector,
)

@Composable
private fun BottomBarItem(
    tab: LiqiangBottomTab,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val contentColor = if (selected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(onClick = onClick, modifier = modifier, color = Color.Transparent) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(imageVector = tab.icon, contentDescription = tab.label, tint = contentColor)
            Text(
                text = tab.label,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor,
                textAlign = TextAlign.Center,
            )
        }
    }
}
