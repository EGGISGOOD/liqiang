package com.liqiang.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination
import com.liqiang.feature.discovery.navigation.FishPondRoute
import com.liqiang.feature.discovery.navigation.HomeRoute
import com.liqiang.feature.messaging.navigation.MessagesRoute
import com.liqiang.feature.profile.navigation.ProfileRoute

/** 底部导航 4 个顶层目的地（PSD §2.3；中央"发布"不占位、弹 PostEntryOverlay）。 */
enum class TopLevelDestination(
    val label: String,
    val icon: ImageVector,
    val route: Any,
    /** 判断当前目的地是否属于该顶层标签。
     * navigation 2.10 的 KClass/reified hasRoute 重载均为库内受限 API，
     * 改为比对路由模式串：无参 object 路由的模式串即其序列化 serialName（全限定类名）。 */
    val matches: (NavDestination) -> Boolean,
) {
    HOME(
        label = "首页",
        icon = Icons.Default.Home,
        route = HomeRoute,
        matches = { it.route == HomeRoute::class.qualifiedName },
    ),
    FISH_POND(
        label = "会玩",
        icon = Icons.Default.Place,
        route = FishPondRoute,
        matches = { it.route == FishPondRoute::class.qualifiedName },
    ),
    MESSAGES(
        label = "消息",
        icon = Icons.AutoMirrored.Filled.Send,
        route = MessagesRoute,
        matches = { it.route == MessagesRoute::class.qualifiedName },
    ),
    PROFILE(
        label = "我的",
        icon = Icons.Default.Person,
        route = ProfileRoute,
        matches = { it.route == ProfileRoute::class.qualifiedName },
    ),
}
