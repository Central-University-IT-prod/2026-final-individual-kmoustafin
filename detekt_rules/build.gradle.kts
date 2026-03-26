import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.jvm)
}

java {
    sourceCompatibility = JavaVersion.toVersion(androidConfig.versions.java.get())
    targetCompatibility = JavaVersion.toVersion(androidConfig.versions.java.get())
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.valueOf(androidConfig.versions.kotlinJvmTargetName.get())
    }
}

dependencies {
    // Kotlin
    implementation(libs.kotlin.stdlib)

    // Detekt
    implementation(libs.detekt.api)
    implementation(libs.detekt.cli)
}