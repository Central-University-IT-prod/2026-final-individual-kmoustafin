plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.teils.feature.order.details"
    compileSdk {
        version = release(androidConfig.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        minSdk = androidConfig.versions.minSdk.get().toInt()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.toVersion(androidConfig.versions.java.get())
        targetCompatibility = JavaVersion.toVersion(androidConfig.versions.java.get())
    }
    kotlinOptions {
        jvmTarget = androidConfig.versions.kotlinJvmTarget.get()
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // Internal
    implementation(projects.sources.core.uikit)
    implementation(projects.sources.core.vibration)
    implementation(projects.sources.core.money)
    implementation(projects.sources.core.time)
    implementation(projects.sources.common.ai)
    implementation(projects.sources.common.table)
    implementation(projects.sources.common.orders)
    implementation(projects.sources.common.loans)
    implementation(projects.sources.common.currency)

    // Dagger Hilt
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation.compose)
    ksp(libs.hilt.android.compiler)

    // Jetpack Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.foundation.layout)
}