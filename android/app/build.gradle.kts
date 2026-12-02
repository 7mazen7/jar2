plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.chaquo.python")
}

android {
    namespace = "com.solhelper.app"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.solhelper.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "0.9.0"
        ndk { abiFilters += listOf("arm64-v8a", "x86_64") }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

// Python engines are shared with the desktop tools: copy them into the
// folder Chaquopy reads (app/src/main/python) before every build.
val syncPython by tasks.registering(Sync::class) {
    from("../../solver") { exclude("**/__pycache__/**") }
    from("../../vision") { exclude("**/__pycache__/**") }
    into("src/main/python")
}
tasks.matching { it.name == "preBuild" }.configureEach {
    dependsOn(syncPython)
}

chaquopy {
    defaultConfig {
        version = "3.11"
        pip {
            install("numpy")
            install("opencv-python-headless")
        }
    }
}
        
