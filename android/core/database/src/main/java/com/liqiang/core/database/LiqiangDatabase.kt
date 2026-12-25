package com.liqiang.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.liqiang.core.database.dao.ListingDao
import com.liqiang.core.database.dao.ListingRemoteKeyDao
import com.liqiang.core.database.entity.ListingEntity
import com.liqiang.core.database.entity.ListingRemoteKeyEntity

@Database(
    entities = [
        ListingEntity::class,
        ListingRemoteKeyEntity::class,
    ],
    version = 1,
    exportSchema = false, // TODO(M2)：接入 schema 导出 + 版本迁移测试
)
abstract class LiqiangDatabase : RoomDatabase() {

    abstract fun listingDao(): ListingDao

    abstract fun listingRemoteKeyDao(): ListingRemoteKeyDao
}
