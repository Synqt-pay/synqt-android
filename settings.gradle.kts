pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositories { google(); mavenCentral() }
}
rootProject.name = "synqt-android-ui"
include(":synqt-sdk-ui")

// The payment sheet builds against the core from source: check out synqt-pay/synqt-android-core as `android-core` next to this repo.
includeBuild("../android-core") {
    dependencySubstitution { substitute(module("com.synqt:synqt-android-core")).using(project(":synqt-sdk-core")) }
}
