plugins {
    `kotlin-dsl`
}

repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    implementation(libs.build.gradle)
    implementation(libs.kotlin.plugin)
    implementation(libs.compose.gradle.plugin)
    // Registers org.jetbrains.kotlin.plugin.compose plugin ID (Kotlin 2.0+)
    implementation(libs.kotlin.compose.compiler.gradle.plugin)
}
