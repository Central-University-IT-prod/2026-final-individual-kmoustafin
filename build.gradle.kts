import io.gitlab.arturbosch.detekt.Detekt

plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt.android) apply false
    alias(libs.plugins.detekt)
}

dependencies {
    detektPlugins(projects.detektRules)
}

detekt {
    toolVersion = "1.23.8"
    allRules = false
    autoCorrect = false
    buildUponDefaultConfig = false
    parallel = true
}

tasks.withType<Detekt>().configureEach {
    buildUponDefaultConfig = false
    allRules = false
    autoCorrect = false

    setSource(files(rootProject.projectDir))

    exclude(
        "**/build/**",
        "**/.gradle/**",
        "**/out/**",
        "**/generated/**",
        "**/src/test/**",
        "**/src/androidTest/**",
        "**/src/*Test/**"
    )
    
    config.setFrom(files("$rootDir/detekt/config.yml"))

    reports {
        xml.required.set(true)
        html.required.set(true)
        txt.required.set(true)
        sarif.required.set(true)
        md.required.set(true)
    }
}