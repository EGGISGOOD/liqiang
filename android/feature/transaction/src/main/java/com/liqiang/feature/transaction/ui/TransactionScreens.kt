package com.liqiang.feature.transaction.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/** 确认订单页（PSD 4.10）：地址 + 商品核对 + 支付方式 + 底部"立即支付"。骨架占位，M2。 */
@Composable
fun CheckoutConfirmation(
    listingId: String,
    modifier: Modifier = Modifier,
) {
    TransactionPlaceholder(title = "确认订单", subtitle = "listingId=$listingId")
}

/** 地址管理页（PSD 4.11）。骨架占位，M3。 */
@Composable
fun AddressManagementScreen(modifier: Modifier = Modifier) {
    TransactionPlaceholder(title = "地址管理")
}

/** 订单列表页（PSD 4.12）：全部/待付款/待发货/待收货/已完成。骨架占位，M3。 */
@Composable
fun OrderListScreen(
    tab: String,
    modifier: Modifier = Modifier,
) {
    TransactionPlaceholder(title = "订单列表", subtitle = "tab=$tab")
}

/** 订单详情 · 待发货（PSD 4.13）：粉色状态头 + 联系卖家/申请退款。骨架占位，M3。 */
@Composable
fun OrderDetailPendingShipment(
    orderId: String,
    modifier: Modifier = Modifier,
) {
    TransactionPlaceholder(title = "订单详情 · 待发货", subtitle = "orderId=$orderId")
}

/** 订单详情 · 交易成功（PSD 4.14）：物流回顾 + 立即评价/再次购买。骨架占位，M3。 */
@Composable
fun OrderDetailCompleted(
    orderId: String,
    modifier: Modifier = Modifier,
) {
    TransactionPlaceholder(title = "订单详情 · 交易成功", subtitle = "orderId=$orderId")
}

@Composable
private fun TransactionPlaceholder(title: String, subtitle: String = "") {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = if (subtitle.isBlank()) title else "$title\n（骨架占位：$subtitle）",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
