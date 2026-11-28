pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    plugins {
        id("com.android.library") version "9.5.3"
        id("org.jetbrains.kotlin.plugin.compose") version "2.4.21"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "bioscankit-android"

// 与 BioScanKit-iOS 的 6 个 pod 一一对应。
include(":analytics")
include(":design")
include(":settings")
include(":capture")
include(":paywall")
include(":cloudsync")
include(":cloudsync-drive")
