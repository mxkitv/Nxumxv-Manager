import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "ru.naumov.nxumxvmanager.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.android.tools.common)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    compileOnly(libs.room.gradlePlugin)
    implementation(libs.detekt.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplicationCompose") {
            id = libs.plugins.nxumxvmanager.android.application.compose.get().pluginId
            implementationClass = "AndroidApplicationComposeConventionPlugin"
        }
        register("androidApplication") {
            id = libs.plugins.nxumxvmanager.android.application.asProvider().get().pluginId
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = libs.plugins.nxumxvmanager.android.library.asProvider().get().pluginId
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidLibraryCompose") {
            id = libs.plugins.nxumxvmanager.android.library.compose.get().pluginId
            implementationClass = "AndroidLibraryComposeConventionPlugin"
        }
        register("androidFeature") {
            id = libs.plugins.nxumxvmanager.android.feature.get().pluginId
            implementationClass = "AndroidFeatureConventionPlugin"
        }
        register("koin") {
            id = libs.plugins.nxumxvmanager.koin.get().pluginId
            implementationClass = "KoinConventionPlugin"
        }
        register("androidRoom") {
            id = libs.plugins.nxumxvmanager.android.room.get().pluginId
            implementationClass = "AndroidRoomConventionPlugin"
        }
        register("androidDetekt") {
            id = libs.plugins.nxumxvmanager.android.detekt.get().pluginId
            implementationClass = "DetektConventionPlugin"
        }
        register("jvmLibrary") {
            id = libs.plugins.nxumxvmanager.jvm.library.get().pluginId
            implementationClass = "JvmLibraryConventionPlugin"
        }
    }
}