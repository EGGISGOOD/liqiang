package com.liqiang.feature.messaging.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.liqiang.feature.messaging.ui.ChatDetailScreen
import com.liqiang.feature.messaging.ui.MessageCenterScreen
import kotlinx.serialization.Serializable

/** PSD 4.8 消息中心列表 */
@Serializable
data object MessagesRoute

/** PSD 4.9 聊天详情页 */
@Serializable
data class ChatRoute(val peerId: String)

fun NavGraphBuilder.messagingGraph(onChatClick: (String) -> Unit) {
    composable<MessagesRoute> {
        MessageCenterScreen(onChatClick = onChatClick)
    }
    composable<ChatRoute> { entry ->
        ChatDetailScreen(peerId = entry.toRoute<ChatRoute>().peerId)
    }
}
