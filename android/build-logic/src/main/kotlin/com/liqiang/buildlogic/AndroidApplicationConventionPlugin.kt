package com.liqiang.buildlogic

import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.android.application")
            }

            extensions.configure<ApplicationExtension> {
                // compose-bom 2026.12 / coil 3.7 要求 compileSdk ≥ 37.1，锁定 37.2
                compileSdk {
                    version = release(37) {
                        minorApiLevel = 2
                    }
                }
                defaultConfig {
                    minSdk = 26
                    targetSdk = 37
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                }
                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                }
                packaging {
                    resources.excludes += "/META-INF/AL2.0"
                    resources.excludes += "/META-INF/LGPL2.1"
                }
            }
        }
    }
}
