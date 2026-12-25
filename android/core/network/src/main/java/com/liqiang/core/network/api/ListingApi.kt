package com.liqiang.core.network.api

import com.liqiang.core.network.dto.ListingDto
import com.liqiang.core.network.dto.ListingPageDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/** 商品域 API（技术方案 §7.1）。 */
interface ListingApi {

    @GET("v1/listings")
    suspend fun feed(
        @Query("page") page: Int = 1,
        @Query("size") size: Int = 20,
    ): ListingPageDto

    @GET("v1/listings/{id}")
    suspend fun detail(@Path("id") id: String): ListingDto
}
