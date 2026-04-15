plugins {
    `kmp-common-library`
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "ru.kheynov.kabanchik.entities"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kotlinx.datetime)
        }
    }
}
