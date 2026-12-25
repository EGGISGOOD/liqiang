package com.liqiang.feature.profile.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.liqiang.feature.profile.ui.AccountSettingsScreen
import com.liqiang.feature.profile.ui.EditProfileScreen
import com.liqiang.feature.profile.ui.ProfileCenterScreen
import com.liqiang.feature.profile.ui.SesameCreditScreen
import kotlinx.serialization.Serializable

/** PSD 4.19 个人中心页 */
@Serializable
data object ProfileRoute

/** PSD 4.20 芝麻信用详情页 */
@Serializable
data object SesameCreditRoute

/** PSD 4.21 编辑个人资料页 */
@Serializable
data object EditProfileRoute

/** PSD 4.22 账户设置页 */
@Serializable
data object SettingsRoute

fun NavGraphBuilder.profileGraph() {
    composable<ProfileRoute> { ProfileCenterScreen() }
    composable<SesameCreditRoute> { SesameCreditScreen() }
    composable<EditProfileRoute> { EditProfileScreen() }
    composable<SettingsRoute> { AccountSettingsScreen() }
}
