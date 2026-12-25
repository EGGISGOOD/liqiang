package com.liqiang.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class LiqiangApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        // 合规要求（技术方案 §9）：第三方 SDK 初始化统一收拢，隐私同意前零初始化
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
    }
}
