plugins {
    id("liqiang.android.library")
    id("liqiang.android.hilt")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.liqiang.core.database"
}

dependencies {
    implementation(project(":core:model"))
    implementation(libs.bundles.room)
    implementation(libs.bundles.paging)

    ksp(libs.androidx.room.compiler)
}
