package com.liqiang.core.model

/** 订单（状态机见技术方案 §6.6，客户端不推导状态，一律以服务端为准）。 */
data class Order(
    val id: String,
    val listingId: String,
    val listingTitle: String,
    val listingCoverUrl: String?,
    val buyerId: String,
    val sellerId: String,
    val status: OrderStatus,
    val priceCents: Long,
    val shippingFeeCents: Long,
    val createdAtEpochMs: Long,
    val paidAtEpochMs: Long?,
    val shippedAtEpochMs: Long?,
    val completedAtEpochMs: Long?,
    val trackingNo: String?,
)

enum class OrderStatus {
    PENDING_PAYMENT,
    PENDING_SHIPMENT,
    PENDING_RECEIPT,
    COMPLETED,
    CLOSED,
    REFUNDING,
    REFUNDED,
}
