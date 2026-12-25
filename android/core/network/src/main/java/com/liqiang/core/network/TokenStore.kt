package com.liqiang.core.network

/**
 * 令牌存取抽象（技术方案 §6.3：Access + Refresh，DataStore 加密存储）。
 * 实现在 :core:data，网络层仅依赖接口。
 */
interface TokenStore {
    suspend fun accessToken(): String?

    suspend fun refreshToken(): String?

    suspend fun save(accessToken: String, refreshToken: String)

    suspend fun clear()
}
