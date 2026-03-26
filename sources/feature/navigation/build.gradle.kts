plugins {
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.teils.feature.navigation"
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
    implementation(projects.sources.common.loans)
    implementation(projects.sources.feature.tabs)
    implementation(projects.sources.feature.loanDetails)
    implementation(projects.sources.feature.orderForm)
    implementation(projects.sources.feature.orderPreview)
    implementation(projects.sources.feature.orderDetails)

    // Jetpack Navigation 3
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.viewmodel)
}