package com.liqiang.feature.payment.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.liqiang.feature.payment.ui.CashierScreen
import com.liqiang.feature.payment.ui.PaymentResultScreen
import kotlinx.serialization.Serializable

/** P0 收银台（PSD 6.2 缺口补齐） */
@Serializable
data class CashierRoute(val orderId: String)

/** P0 支付结果页 */
@Serializable
data class PaymentResultRoute(val orderId: String)

fun NavGraphBuilder.paymentGraph() {
    composable<CashierRoute> { entry ->
        CashierScreen(orderId = entry.toRoute<CashierRoute>().orderId)
    }
    composable<PaymentResultRoute> { entry ->
        PaymentResultScreen(orderId = entry.toRoute<PaymentResultRoute>().orderId)
    }
}
