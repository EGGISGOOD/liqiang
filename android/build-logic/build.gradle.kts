import org.gradle.plugin.use.PluginDependency

plugins { `kotlin-dsl` }

dependencies {
    compileOnly(pluginMarker(libs.plugins.android.application))
    compileOnly(pluginMarker(libs.plugins.android.library))
    compileOnly(pluginMarker(libs.plugins.kotlin.android))
    compileOnly(pluginMarker(libs.plugins.kotlin.compose))
    compileOnly(pluginMarker(libs.plugins.kotlin.serialization))
    compileOnly(pluginMarker(libs.plugins.ksp))
    compileOnly(pluginMarker(libs.plugins.hilt))
}

gradlePlugin {
    plugins {
        register("androidApplicationConvention") {
            id = "liqiang.android.application"
            implementationClass = "com.liqiang.buildlogic.AndroidApplicationConventionPlugin"
        }
        register("androidLibraryConvention") {
            id = "liqiang.android.library"
            implementationClass = "com.liqiang.buildlogic.AndroidLibraryConventionPlugin"
        }
        register("androidComposeConvention") {
            id = "liqiang.android.compose"
            implementationClass = "com.liqiang.buildlogic.AndroidComposeConventionPlugin"
        }
        register("androidHiltConvention") {
            id = "liqiang.android.hilt"
            implementationClass = "com.liqiang.buildlogic.AndroidHiltConventionPlugin"
        }
        register("androidFeatureConvention") {
            id = "liqiang.android.feature"
            implementationClass = "com.liqiang.buildlogic.AndroidFeatureConventionPlugin"
        }
    }
}

fun pluginMarker(plugin: Provider<PluginDependency>): Provider<String> =
    plugin.map { "${it.pluginId}:${it.pluginId}.gradle.plugin:${it.version}" }
