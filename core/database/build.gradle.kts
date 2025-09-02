plugins {
    alias(libs.plugins.nxumxvmanager.android.library)
    alias(libs.plugins.nxumxvmanager.android.room)
    alias(libs.plugins.nxumxvmanager.koin)
}

android {
    namespace = "ru.naumov.nxumxvmanager.core.database"
}

dependencies {
    api(projects.core.model)

    implementation(libs.kotlinx.datetime)
}