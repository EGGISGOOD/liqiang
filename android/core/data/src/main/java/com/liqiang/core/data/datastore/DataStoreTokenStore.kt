package com.liqiang.core.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.liqiang.core.network.TokenStore
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

@Singleton
class DataStoreTokenStore @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : TokenStore {

    override suspend fun accessToken(): String? =
        dataStore.data.map { it[KEY_ACCESS] }.firstOrNull()

    override suspend fun refreshToken(): String? =
        dataStore.data.map { it[KEY_REFRESH] }.firstOrNull()

    override suspend fun save(accessToken: String, refreshToken: String) {
        dataStore.edit {
            it[KEY_ACCESS] = accessToken
            it[KEY_REFRESH] = refreshToken
        }
    }

    override suspend fun clear() {
        dataStore.edit {
            it.remove(KEY_ACCESS)
            it.remove(KEY_REFRESH)
        }
    }

    private companion object {
        val KEY_ACCESS = stringPreferencesKey("access_token")
        val KEY_REFRESH = stringPreferencesKey("refresh_token")
    }
}
