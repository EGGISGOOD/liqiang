package com.liqiang.feature.selling.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.liqiang.core.ui.component.LiqiangButton
import com.liqiang.core.ui.component.LiqiangButtonVariant

/**
 * 发布入口弹窗（PSD 4.5）：毛玻璃悬浮菜单 + 三大入口。
 * 毛玻璃（backgroundBlur）M2 接；发布跳转 CreateListingRoute（M2 接导航）。
 */
@Composable
fun PostEntryOverlay(
    onDismiss: () -> Unit,
    onPostIdle: () -> Unit,
    onPostDemand: () -> Unit,
    onRecycleToCash: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f))
                .clickable(onClick = onDismiss),
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                LiqiangButton(text = "发闲置", onClick = onPostIdle)
                LiqiangButton(text = "发需求", onClick = onPostDemand)
                LiqiangButton(
                    text = "取消",
                    onClick = onDismiss,
                    variant = LiqiangButtonVariant.Secondary,
                )
            }
        }
    }
}

/** 创建商品表单（PSD 4.6）：多图/视频、标题描述、分类、发货方式、草稿。骨架占位。 */
@Composable
fun CreateListingForm(modifier: Modifier = Modifier) {
    SellingPlaceholder(title = "创建商品", subtitle = "多图上传 · 语音描述 · 草稿自动保存（M2）")
}

/** 价格设置页（PSD 4.7）：大数字键盘 + 原价/转让价/运费 + 参考价提示。骨架占位。 */
@Composable
fun SetPriceDetails(
    draftId: String,
    modifier: Modifier = Modifier,
) {
    SellingPlaceholder(title = "价格设置", subtitle = "draftId=$draftId")
}

@Composable
private fun SellingPlaceholder(title: String, subtitle: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = "$title\n（骨架占位：$subtitle）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
