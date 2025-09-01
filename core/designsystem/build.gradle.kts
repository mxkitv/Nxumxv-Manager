plugins {
    alias(libs.plugins.nxumxvmanager.android.library)
    alias(libs.plugins.nxumxvmanager.android.library.compose)
}

android {
    namespace = "ru.naumov.nxumxvmanager.core.designsystem"
}

dependencies {
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.material.iconsExtended)
    api(libs.androidx.compose.material3)
    api(libs.androidx.compose.runtime)

    implementation(libs.coil.kt.compose)
}