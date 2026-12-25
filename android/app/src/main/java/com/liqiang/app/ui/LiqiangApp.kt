package com.liqiang.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.liqiang.app.navigation.LiqiangNavHost
import com.liqiang.app.navigation.TopLevelDestination
import com.liqiang.core.ui.component.LiqiangBottomBar
import com.liqiang.core.ui.component.LiqiangBottomTab
import com.liqiang.feature.selling.ui.PostEntryOverlay

/**
 * 应用壳：底部导航（PSD §2.3）+ 中央"发布"弹窗 + 各 feature 导航图。
 */
@Composable
fun LiqiangApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val topLevelDestinations = TopLevelDestination.entries
    val currentTabIndex = topLevelDestinations.indexOfFirst { destination ->
        currentDestination != null && destination.matches(currentDestination)
    }

    var showPostEntry by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            // 仅顶层页展示底部导航；二级页（聊天/下单等）全屏
            if (currentTabIndex >= 0) {
                LiqiangBottomBar(
                    tabs = topLevelDestinations.map {
                        LiqiangBottomTab(label = it.label, icon = it.icon)
                    },
                    selectedTabIndex = currentTabIndex,
                    onTabSelected = { index ->
                        navController.navigate(topLevelDestinations[index].route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onPublishClick = { showPostEntry = true },
                )
            }
        },
    ) { innerPadding ->
        LiqiangNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding),
        )
    }

    if (showPostEntry) {
        PostEntryOverlay(
            onDismiss = { showPostEntry = false },
            onPostIdle = {
                showPostEntry = false
                // TODO(M2)：跳转 CreateListingRoute
            },
            onPostDemand = { showPostEntry = false },
            onRecycleToCash = { showPostEntry = false },
        )
    }
}
