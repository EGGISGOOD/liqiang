package com.liqiang.feature.profile.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/** 个人中心页（PSD 4.19）：浅粉渐变顶部 + 芝麻信用分 + 互动数据 + 功能入口。骨架占位，M3。 */
@Composable
fun ProfileCenterScreen(modifier: Modifier = Modifier) {
    ProfilePlaceholder(title = "个人中心")
}

/** 芝麻信用详情页（PSD 4.20）：粉色仪表盘 + 信任维度。骨架占位，M3。 */
@Composable
fun SesameCreditScreen(modifier: Modifier = Modifier) {
    ProfilePlaceholder(title = "芝麻信用")
}

/** 编辑个人资料页（PSD 4.21）。骨架占位，M3。 */
@Composable
fun EditProfileScreen(modifier: Modifier = Modifier) {
    ProfilePlaceholder(title = "编辑资料")
}

/** 账户设置页（PSD 4.22）：账号安全/隐私/通用 + 退出登录。骨架占位，M3。 */
@Composable
fun AccountSettingsScreen(modifier: Modifier = Modifier) {
    ProfilePlaceholder(title = "账户设置")
}

@Composable
private fun ProfilePlaceholder(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = "$title\n（骨架占位，M3 实现）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
