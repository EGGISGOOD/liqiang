package com.liqiang.core.model

import org.junit.Assert.assertEquals
import org.junit.Test

class OrderTest {

    @Test
    fun `订单状态机覆盖技术方案定义的全部状态`() {
        val expected = listOf(
            "PENDING_PAYMENT", "PENDING_SHIPMENT", "PENDING_RECEIPT",
            "COMPLETED", "CLOSED", "REFUNDING", "REFUNDED",
        )
        assertEquals(expected, OrderStatus.entries.map { it.name })
    }
}
