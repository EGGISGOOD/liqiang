package com.liqiang.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ListingDto(
    @SerialName("id") val id: String,
    @SerialName("title") val title: String,
    @SerialName("price_cents") val priceCents: Long,
    @SerialName("cover_url") val coverUrl: String? = null,
    @SerialName("seller_avatar_url") val sellerAvatarUrl: String? = null,
    @SerialName("distance_meters") val distanceMeters: Int? = null,
    @SerialName("updated_at") val updatedAtEpochMs: Long,
)

@Serializable
data class ListingPageDto(
    @SerialName("items") val items: List<ListingDto>,
    @SerialName("page") val page: Int,
    @SerialName("has_more") val hasMore: Boolean,
)
