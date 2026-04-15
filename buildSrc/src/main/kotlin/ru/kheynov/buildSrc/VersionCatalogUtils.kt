package ru.kheynov.buildSrc

import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension

private val Project.catalog: VersionCatalog
    get() = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

private fun VersionCatalog.version(alias: String): String =
    findVersion(alias).get().requiredVersion

val Project.buildToolsVersion: String
    get() = catalog.version("buildToolsVersion")

val Project.compileSdkVersion: Int
    get() = catalog.version("compileSdkVersion").toInt()

val Project.minSdkVersion: Int
    get() = catalog.version("minSdk").toInt()

val Project.targetSdk: Int
    get() = catalog.version("targetSdk").toInt()

val Project.javaVersion: JavaVersion
    get() = JavaVersion.toVersion(catalog.version("java"))

val Project.jvmTarget: String
    get() = catalog.version("java")
