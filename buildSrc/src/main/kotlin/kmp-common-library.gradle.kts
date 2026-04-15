import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import ru.kheynov.buildSrc.buildToolsVersion
import ru.kheynov.buildSrc.compileSdkVersion
import ru.kheynov.buildSrc.javaVersion
import ru.kheynov.buildSrc.jvmTarget
import ru.kheynov.buildSrc.minSdkVersion

plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.multiplatform")
}

kotlin {
    androidTarget {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.fromTarget(project.jvmTarget))
        }
    }
    iosX64()
    iosArm64()
    iosSimulatorArm64()
    jvm()

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

android {
    compileSdk = project.compileSdkVersion
    buildToolsVersion = project.buildToolsVersion

    defaultConfig {
        minSdk = project.minSdkVersion
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = project.javaVersion
        targetCompatibility = project.javaVersion
    }
}
