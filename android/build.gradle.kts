// 根工程聚合声明插件版本（apply false），使主构建类路径携带 AGP/Kotlin 等，
// build-logic 约定插件以 compileOnly 方式引用其 API（标准复合构建插件模式）
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt) apply false
}
