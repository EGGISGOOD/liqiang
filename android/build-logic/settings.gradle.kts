rootProject.name = "liqiang-build-logic"

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    versionCatalogs {
        // 与主工程共用同一份版本目录
        create("libs") { from(files("../gradle/libs.versions.toml")) }
    }
}
