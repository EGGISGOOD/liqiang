package com.liqiang.core.database.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.liqiang.core.database.entity.ListingEntity

@Dao
interface ListingDao {

    @Upsert
    suspend fun upsertAll(items: List<ListingEntity>)

    @Query("SELECT * FROM listing ORDER BY updatedAtEpochMs DESC")
    fun pagingSource(): PagingSource<Int, ListingEntity>

    @Query("DELETE FROM listing")
    suspend fun clear()
}

@Dao
interface ListingRemoteKeyDao {

    @Upsert
    suspend fun upsert(key: com.liqiang.core.database.entity.ListingRemoteKeyEntity)

    @Query("SELECT * FROM listing_remote_key WHERE label = :label")
    suspend fun key(label: String): com.liqiang.core.database.entity.ListingRemoteKeyEntity?

    @Query("DELETE FROM listing_remote_key")
    suspend fun clear()
}
