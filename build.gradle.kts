// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    // The buildscript block is evaluated before the rest of this file, so these
    // can't be shared with the extras below. Keep them in sync.
    val kotlinVersion = "2.4.0"
    val hiltVersion = "2.59.1"

    repositories {
        maven { url = uri("https://plugins.gradle.org/m2/") }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:9.5.0")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlinVersion")
        classpath(libs.androidx.navigation.safe.args.gradle.plugin)
        classpath("com.google.dagger:hilt-android-gradle-plugin:$hiltVersion")
        classpath(libs.protobuf.gradle.plugin)
    }
}

plugins {
    id("com.google.devtools.ksp") version "2.3.6" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.4.0" apply false
}

// Shared properties read by subprojects (:app uses hilt_version; the MaterialBanner
// submodule's Groovy script reads setup, release and versions).
val kotlinVersion = "2.4.0"
extra["kotlin_version"] = kotlinVersion
extra["hilt_version"] = "2.59.1"
extra["setup"] = mapOf(
    "compileSdk" to 36,
    "minSdk" to 29,
    "targetSdk" to 36,
)
extra["release"] = mapOf(
    "versionCode" to 4,
    "versionName" to "2.0.0",
    "appVersionCode" to 4,
    "appVersionName" to "2.0.0",
)
extra["versions"] = mapOf(
    "kotlin" to kotlinVersion,
    "androidX_core" to "1.15.0",
    "material" to "1.12.0",
)

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}

allprojects {
    repositories {
        maven { url = uri("https://plugins.gradle.org/m2/") }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
