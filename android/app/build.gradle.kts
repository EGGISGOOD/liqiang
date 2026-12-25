plugins {
    id("liqiang.android.application")
    id("liqiang.android.compose")
    id("liqiang.android.hilt")
}

android {
    namespace = "com.liqiang.app"

    defaultConfig {
        applicationId = "com.liqiang.app"
        versionCode = 1
        versionName = "0.1.0"
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
        }
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
}

dependencies {
    implementation(project(":core:ui"))
    implementation(project(":core:model"))
    implementation(project(":core:common"))
    implementation(project(":core:data"))

    implementation(project(":feature:discovery"))
    implementation(project(":feature:selling"))
    implementation(project(":feature:messaging"))
    implementation(project(":feature:transaction"))
    implementation(project(":feature:review"))
    implementation(project(":feature:seller"))
    implementation(project(":feature:profile"))
    implementation(project(":feature:auth"))
    implementation(project(":feature:payment"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.timber)
}
