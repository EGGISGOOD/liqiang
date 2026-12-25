plugins {
    id("liqiang.android.library")
    id("liqiang.android.hilt")
}

android {
    namespace = "com.liqiang.core.common"
}

dependencies {
    implementation(libs.kotlinx.coroutines.android)
}
