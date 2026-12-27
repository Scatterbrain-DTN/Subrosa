import com.google.protobuf.gradle.proto

plugins {
    id("com.android.application")
    id("androidx.navigation.safeargs.kotlin")
    id("com.google.devtools.ksp")
    id("dagger.hilt.android.plugin")
    id("com.google.protobuf")
}

val protobufVersion = "4.30.2"
val hiltVersion = rootProject.extra["hilt_version"] as String

android {
    namespace = "net.ballmerlabs.subrosa"
    compileSdk = 37

    defaultConfig {
        applicationId = "net.ballmerlabs.subrosa"
        minSdk = 29
        targetSdk = 37
        versionCode = 21
        versionName = "1.2.7"
        multiDexEnabled = true
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        javaCompileOptions {
            annotationProcessorOptions {
                arguments += mapOf(
                    "room.incremental" to "true",
                    "room.schemaLocation" to "$projectDir/schemas",
                )
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }

    buildFeatures {
        viewBinding = true
    }

    sourceSets {
        getByName("main") {
            java.srcDir(protobuf.generatedFilesBaseDir)
            java.srcDir("$projectDir/src/main/proto")
            proto {
                setSrcDirs(listOf("src/main/proto"))
            }
        }
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
    arg("room.incremental", "true")
}

repositories {
    maven { url = uri("https://plugins.gradle.org/m2/") }
    google()
    mavenCentral()
    gradlePluginPortal()
    maven { url = uri("https://jitpack.io") }
}

protobuf {
    protoc {
        artifact = "com.google.protobuf:protoc:$protobufVersion"
    }
    generateProtoTasks {
        all().forEach { task ->
            task.builtins {
                maybeCreate("java").option("lite")
                maybeCreate("kotlin")
            }
        }
    }
}

// KSP needs the generated protobuf sources.
tasks.matching { it.name.contains("kspDebugKotlin") }.configureEach {
    dependsOn("generateDebugProto")
}
tasks.matching { it.name.contains("kspReleaseKotlin") }.configureEach {
    dependsOn("generateReleaseProto")
}

dependencies {
    implementation(libs.androidx.room.runtime.v261)
    implementation(libs.androidx.room.ktx.v261)
    ksp(libs.androidx.room.compiler.v261)

    // reflect for logging
    implementation(libs.kotlin.reflect)

    // optional - Paging 3 Integration
    implementation(libs.androidx.room.paging)
    implementation(libs.kotlin.stdlib)
    implementation(libs.androidx.core.ktx)
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation(libs.androidx.navigation.fragment.ktx.v288)
    implementation(libs.androidx.navigation.ui.ktx.v288)
    implementation(libs.android.identicons)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx.v287)
    implementation(libs.hilt.android.v251)
    implementation(libs.protobuf.kotlin)
    implementation(libs.androidx.recyclerview)
    implementation(libs.androidx.preference.ktx)
    implementation(libs.androidx.swiperefreshlayout)
    implementation(project(":sdk"))
    implementation(project(":banner"))
    ksp("com.google.dagger:hilt-compiler:$hiltVersion")
    implementation(libs.dagger)
    ksp(libs.dagger.compiler)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation(libs.androidx.slidingpanelayout)
    ksp(libs.kotlinx.metadata.jvm)
}
