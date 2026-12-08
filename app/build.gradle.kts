plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.alalmie.tvlauncher"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.alalmie.tvlauncher"
        minSdk = 23
        targetSdk = 28
        versionCode = 2
        versionName = "1.0.1-lite"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
        debug {
            applicationIdSuffix = ".debug"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
