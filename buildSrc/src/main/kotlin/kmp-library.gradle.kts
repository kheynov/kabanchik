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
    id("org.jetbrains.compose")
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

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.components.resources)
        }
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
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = project.javaVersion
        targetCompatibility = project.javaVersion
    }
}
