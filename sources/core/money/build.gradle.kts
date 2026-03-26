plugins {
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.jvm)
}

dependencies {
    // Kotlin
    implementation(libs.kotlin.stdlib)

    // Serialization
    implementation(libs.kotlinx.serialization.json)
}