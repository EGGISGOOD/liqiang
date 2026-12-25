package com.liqiang.core.common.dispatchers

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import kotlin.coroutines.CoroutineContext

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class Dispatcher(val value: LiqiangDispatchers)

enum class LiqiangDispatchers { Default, IO, Main }

@Module
@InstallIn(SingletonComponent::class)
object DispatchersModule {

    @Provides
    @Dispatcher(LiqiangDispatchers.Default)
    fun defaultDispatcher(): CoroutineContext = kotlinx.coroutines.Dispatchers.Default

    @Provides
    @Dispatcher(LiqiangDispatchers.IO)
    fun ioDispatcher(): CoroutineContext = kotlinx.coroutines.Dispatchers.IO

    @Provides
    @Dispatcher(LiqiangDispatchers.Main)
    fun mainDispatcher(): CoroutineContext = kotlinx.coroutines.Dispatchers.Main
}
