package com.liqiang.core.model

/** 商品（技术方案 §7.1 契约对应领域模型）。 */
data class Listing(
    val id: String,
    val title: String,
    val description: String,
    val priceCents: Long,
    val originalPriceCents: Long?,
    val condition: ListingCondition,
    val categoryId: String,
    val sellerId: String,
    val imageUrls: List<String>,
    val locationName: String,
    val distanceMeters: Int?,
    val favoriteCount: Int,
    val createdAtEpochMs: Long,
)

enum class ListingCondition { BRAND_NEW, LIKE_NEW, GOOD, FAIR }
