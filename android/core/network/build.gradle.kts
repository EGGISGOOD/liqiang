plugins {
    id("liqiang.android.library")
    id("liqiang.android.hilt")
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "com.liqiang.core.network"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:common"))

    implementation(libs.bundles.network)
    implementation(libs.kotlinx.coroutines.android)
}
