package com.liqiang.feature.discovery.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.liqiang.feature.discovery.ui.FishPondScreen
import com.liqiang.feature.discovery.ui.HomeDiscoveryScreen
import com.liqiang.feature.discovery.ui.ProductDetailScreen
import com.liqiang.feature.discovery.ui.SearchResultScreen
import kotlinx.serialization.Serializable

// 类型安全路由（技术方案 §5 页面注册表）

/** PSD 4.1 首页方案 A ⭐ 主方案 */
@Serializable
data object HomeRoute

/** PSD 4.2 首页方案 B（一期不实现，路由预留） */
@Serializable
data object HomeMinimalRoute

/** PSD 4.3 搜索结果页 */
@Serializable
data class SearchRoute(val query: String)

/** PSD 4.4 会玩 / 鱼塘页 */
@Serializable
data object FishPondRoute

/** P0 商品详情页（PSD 6.2 缺口补齐） */
@Serializable
data class ListingRoute(val id: String)

fun NavGraphBuilder.discoveryGraph(
    onListingClick: (String) -> Unit,
    onSearchClick: () -> Unit,
) {
    composable<HomeRoute> {
        HomeDiscoveryScreen(
            onListingClick = onListingClick,
            onSearchClick = onSearchClick,
        )
    }
    composable<SearchRoute> { entry ->
        SearchResultScreen(
            query = entry.toRoute<SearchRoute>().query,
            onListingClick = onListingClick,
        )
    }
    composable<FishPondRoute> { FishPondScreen() }
    composable<ListingRoute> { entry ->
        ProductDetailScreen(listingId = entry.toRoute<ListingRoute>().id)
    }
}
