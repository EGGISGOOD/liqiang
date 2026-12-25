package com.liqiang.feature.seller.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.liqiang.feature.seller.ui.MyListingsManagement
import kotlinx.serialization.Serializable

/** PSD 4.17 我发布的管理页（降价弹窗 4.18 为页内 Dialog，无独立路由） */
@Serializable
data object MyListingsRoute

fun NavGraphBuilder.sellerGraph() {
    composable<MyListingsRoute> { MyListingsManagement() }
}
