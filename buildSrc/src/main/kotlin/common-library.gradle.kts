import ru.kheynov.buildSrc.javaVersion

plugins {
    id("java-library")
    id("org.jetbrains.kotlin.jvm")
}

java {
    sourceCompatibility = project.javaVersion
    targetCompatibility = project.javaVersion
}

kotlin {
    jvmToolchain(project.javaVersion.majorVersion.toInt())
}
