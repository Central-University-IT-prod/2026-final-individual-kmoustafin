@file:Suppress("UnstableApiUsage")

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
    versionCatalogs {
        create("androidConfig") {
            from(files("gradle/android.versions.toml"))
        }
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "LoanHub"

include(":app")

include(":detekt_rules")

include(":sources:core:uikit")
include(":sources:core:database")
include(":sources:core:network")
include(":sources:core:vibration")
include(":sources:core:money")
include(":sources:core:mvi")
include(":sources:core:time")
include(":sources:core:loans")
include(":sources:core:serialization")
include(":sources:core:file_manager")

include(":sources:common:loans")
include(":sources:common:loan_calculator")
include(":sources:common:suggestions")
include(":sources:common:orders")
include(":sources:common:currency")
include(":sources:common:hints")
include(":sources:common:table")
include(":sources:common:sdui")
include(":sources:common:ai")

include(":sources:feature:navigation")
include(":sources:feature:tabs")
include(":sources:feature:loans")
include(":sources:feature:loan_details")
include(":sources:feature:order_form")
include(":sources:feature:order_preview")
include(":sources:feature:orders")
include(":sources:feature:order_details")
include(":sources:feature:analytics")
include(":sources:feature:error_handling")