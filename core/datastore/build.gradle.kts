plugins {
    alias(libs.plugins.nxumxvmanager.android.library)
    alias(libs.plugins.nxumxvmanager.koin)
}

android {
    namespace = "ru.naumov.nxumxvmanager.core.datastore"
}

dependencies {
    api(libs.androidx.dataStore)
    api(projects.core.datastoreProto)
    api(projects.core.model)
}