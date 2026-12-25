package com.liqiang.core.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.liqiang.core.database.dao.ListingDao
import com.liqiang.core.database.entity.ListingEntity
import com.liqiang.core.model.Listing
import com.liqiang.core.network.api.ListingApi
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * 商品仓储（SSOT，技术方案 §3.2）。
 * 骨架期：本地 Pager 直出；RemoteMediator（网络刷新 + 远程键）为 M2 接入点。
 */
interface ListingRepository {
    fun feed(): Flow<PagingData<Listing>>

    suspend fun refreshFeed(page: Int)
}

@Singleton
class DefaultListingRepository @Inject constructor(
    private val listingApi: ListingApi,
    private val listingDao: ListingDao,
) : ListingRepository {

    override fun feed(): Flow<PagingData<Listing>> =
        Pager(
            config = PagingConfig(pageSize = 20, initialLoadSize = 40),
            pagingSourceFactory = { listingDao.pagingSource() },
        ).flow.map { pagingData ->
            pagingData.map(ListingEntity::toModel)
        }

    override suspend fun refreshFeed(page: Int) {
        // TODO(M2)：RemoteMediator 接入后由 Mediator 触发；此处保留手动刷新通道
    }
}

private fun ListingEntity.toModel(): Listing = Listing(
    id = id,
    title = title,
    description = "",
    priceCents = priceCents,
    originalPriceCents = null,
    condition = com.liqiang.core.model.ListingCondition.LIKE_NEW,
    categoryId = "",
    sellerId = "",
    imageUrls = listOfNotNull(coverUrl),
    locationName = "",
    distanceMeters = distanceMeters,
    favoriteCount = 0,
    createdAtEpochMs = updatedAtEpochMs,
)
