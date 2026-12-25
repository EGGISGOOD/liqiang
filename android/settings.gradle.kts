pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "liqiang-android"

// 约定插件构建（Convention Plugins，见 build-logic/）
includeBuild("build-logic")

include(":app")
include(
    ":core:ui",
    ":core:common",
    ":core:model",
    ":core:network",
    ":core:database",
    ":core:data",
)
include(
    ":feature:discovery",
    ":feature:selling",
    ":feature:messaging",
    ":feature:transaction",
    ":feature:review",
    ":feature:seller",
    ":feature:profile",
    ":feature:auth",
    ":feature:payment",
)
