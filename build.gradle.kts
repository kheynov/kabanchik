import io.gitlab.arturbosch.detekt.Detekt

plugins {
    // AGP, Kotlin and Compose are already on classpath from buildSrc — not re-declared here.
    alias(libs.plugins.ktor)    apply false
    alias(libs.plugins.detekt)
}

val detektConfigFile = files("config/detekt.yml")
val detektVersion = libs.versions.detekt.get()

subprojects {
    apply(plugin = "io.gitlab.arturbosch.detekt")
    dependencies {
        "detektPlugins"("io.gitlab.arturbosch.detekt:detekt-formatting:$detektVersion")
    }
    tasks.withType<Detekt>().configureEach {
        config.setFrom(detektConfigFile)
        buildUponDefaultConfig = false
        parallel = true
        reports {
            html.required.set(true)
            xml.required.set(true)
        }
    }
}
