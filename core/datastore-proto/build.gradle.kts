plugins {
    alias(libs.plugins.nxumxvmanager.android.library)
    alias(libs.plugins.protobuf)
}

android {
    namespace = "ru.naumov.nxumxvmanager.core.datastore.proto"
}

protobuf {
    protoc {
        artifact = libs.protobuf.protoc.get().toString()
    }
    generateProtoTasks {
        all().configureEach {
            builtins {
                register("kotlin") {
                    option("lite")
                }
            }
        }
    }
}

dependencies {
    api(libs.protobuf.kotlin.lite)
}