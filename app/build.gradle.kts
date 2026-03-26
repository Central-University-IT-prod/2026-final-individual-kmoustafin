plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.teils.loans"
    compileSdk {
        version = release(androidConfig.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        applicationId = "com.teils.loans"
        minSdk = androidConfig.versions.minSdk.get().toInt()
        targetSdk = androidConfig.versions.targetSdk.get().toInt()
        versionCode = androidConfig.versions.versionCode.get().toInt()
        versionName = androidConfig.versions.versionName.get()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    implementation(projects.sources.core.vibration)
    implementation(projects.sources.core.uikit)
    implementation(projects.sources.feature.navigation)
    implementation(projects.sources.feature.errorHandling)

    // Dagger Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)

    // Core
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
}