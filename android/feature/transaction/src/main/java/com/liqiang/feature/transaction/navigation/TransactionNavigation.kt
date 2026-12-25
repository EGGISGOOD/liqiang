package com.liqiang.feature.transaction.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.liqiang.feature.transaction.ui.AddressManagementScreen
import com.liqiang.feature.transaction.ui.CheckoutConfirmation
import com.liqiang.feature.transaction.ui.OrderDetailCompleted
import com.liqiang.feature.transaction.ui.OrderDetailPendingShipment
import com.liqiang.feature.transaction.ui.OrderListScreen
import kotlinx.serialization.Serializable

/** PSD 4.10 确认订单页 */
@Serializable
data class CheckoutRoute(val listingId: String)

/** PSD 4.11 地址管理页 */
@Serializable
data object AddressesRoute

/** PSD 4.12 订单列表页（tab：ALL/PENDING_PAYMENT/...） */
@Serializable
data class OrdersRoute(val tab: String = "ALL")

/** PSD 4.13 订单详情 · 待发货 */
@Serializable
data class OrderRoute(val id: String)

/** PSD 4.14 订单详情 · 交易成功 */
@Serializable
data class OrderCompletedRoute(val id: String)

fun NavGraphBuilder.transactionGraph() {
    composable<CheckoutRoute> { entry ->
        CheckoutConfirmation(listingId = entry.toRoute<CheckoutRoute>().listingId)
    }
    composable<AddressesRoute> { AddressManagementScreen() }
    composable<OrdersRoute> { entry ->
        OrderListScreen(tab = entry.toRoute<OrdersRoute>().tab)
    }
    composable<OrderRoute> { entry ->
        OrderDetailPendingShipment(orderId = entry.toRoute<OrderRoute>().id)
    }
    composable<OrderCompletedRoute> { entry ->
        OrderDetailCompleted(orderId = entry.toRoute<OrderCompletedRoute>().id)
    }
}
