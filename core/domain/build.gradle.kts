plugins {
    alias(libs.plugins.nxumxvmanager.android.library)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "ru.naumov.nxumxvmanager.core.domain"
}

dependencies {
    api(projects.core.data)
    api(projects.core.model)
}