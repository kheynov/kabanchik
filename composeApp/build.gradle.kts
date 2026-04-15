import ru.kheynov.buildSrc.targetSdk

plugins {
    `kmp-application`
}

android {
    namespace = "ru.kheynov.kabanchik"

    defaultConfig {
        applicationId = "ru.kheynov.kabanchik"
        targetSdk = project.targetSdk
        versionCode = 1
        versionName = "1.0"
    }
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(project(":common:entities"))
            implementation(project(":common:utils"))
        }
        androidMain.dependencies {
            implementation(libs.androidx.activity.compose)
            implementation(libs.koin.android)
        }
    }
}
