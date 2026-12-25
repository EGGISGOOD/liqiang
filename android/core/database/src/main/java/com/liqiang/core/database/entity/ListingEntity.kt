package com.liqiang.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** 首页/搜索 feed 缓存（RemoteMediator 写读，见技术方案 §6.1）。 */
@Entity(tableName = "listing")
data class ListingEntity(
    @PrimaryKey val id: String,
    val title: String,
    val priceCents: Long,
    val coverUrl: String?,
    val sellerAvatarUrl: String?,
    val distanceMeters: Int?,
    val updatedAtEpochMs: Long,
)

@Entity(tableName = "listing_remote_key")
data class ListingRemoteKeyEntity(
    @PrimaryKey val label: String,
    val nextPage: Int?,
)
