import ru.naumov.nxumxvmanager.NxumxvManagerBuildType

plugins {
    alias(libs.plugins.nxumxvmanager.android.application)
    alias(libs.plugins.nxumxvmanager.android.application.compose)
}

android {
    namespace = "ru.naumov.nxumxvmanager"

    defaultConfig {
        applicationId = "ru.naumov.nxumxvmanager"
        versionCode = 1
        versionName = "0.0.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            applicationIdSuffix = NxumxvManagerBuildType.DEBUG.applicationIdSuffix
        }
        release {
            isMinifyEnabled = true
            applicationIdSuffix = NxumxvManagerBuildType.RELEASE.applicationIdSuffix
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(projects.core.designsystem)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.lifecycle.runtimeCompose)
    implementation(libs.androidx.navigation.compose)
}