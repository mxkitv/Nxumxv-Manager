plugins {
    alias(libs.plugins.nxumxvmanager.android.library)
    alias(libs.plugins.nxumxvmanager.koin)
}

android {
    namespace = "ru.naumov.nxumxvmanager.core.data"
}

dependencies {
    api(projects.core.database)
    api(projects.core.datastore)
}