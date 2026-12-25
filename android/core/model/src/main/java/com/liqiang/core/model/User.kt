package com.liqiang.core.model

/** 用户（PSD 4.19/4.20 个人中心与芝麻信用展示维度）。 */
data class User(
    val id: String,
    val nickname: String,
    val avatarUrl: String?,
    val bio: String?,
    val gender: Gender?,
    val birthdayEpochMs: Long?,
    val followingCount: Int,
    val followerCount: Int,
    val receivedLikeCount: Int,
    val sesameCreditScore: Int?,
)

enum class Gender { UNKNOWN, MALE, FEMALE }
