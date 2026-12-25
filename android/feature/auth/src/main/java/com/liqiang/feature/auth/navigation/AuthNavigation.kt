package com.liqiang.feature.auth.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.liqiang.feature.auth.ui.LoginRegisterScreen
import kotlinx.serialization.Serializable

/** P0 登录/注册页（PSD 6.2 缺口补齐） */
@Serializable
data object LoginRoute

fun NavGraphBuilder.authGraph() {
    composable<LoginRoute> { LoginRegisterScreen() }
}
