plugins {
    alias(libs.plugins.nxumxvmanager.android.library)
    alias(libs.plugins.nxumxvmanager.android.library.compose)
}

android {
    namespace = "ru.naumov.nxumxvmanager.core.ui"
}

dependencies {
    api(projects.core.designsystem)
    api(projects.core.model)

    implementation(libs.coil.kt.compose)
}