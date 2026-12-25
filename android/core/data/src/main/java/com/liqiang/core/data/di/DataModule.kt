package com.liqiang.core.data.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import com.liqiang.core.data.datastore.DataStoreTokenStore
import com.liqiang.core.data.repository.DefaultListingRepository
import com.liqiang.core.data.repository.ListingRepository
import com.liqiang.core.network.TokenStore
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataBindsModule {

    @Binds
    abstract fun bindTokenStore(impl: DataStoreTokenStore): TokenStore

    @Binds
    abstract fun bindListingRepository(impl: DefaultListingRepository): ListingRepository

    companion object {

        @Provides
        @Singleton
        fun provideDataStore(
            @ApplicationContext context: Context,
        ): DataStore<Preferences> = PreferenceDataStoreFactory.create(
            produceFile = { context.filesDir.resolve("liqiang_prefs.preferences_pb") },
        )
    }
}
