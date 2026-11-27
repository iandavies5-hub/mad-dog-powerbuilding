plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "uk.maddog.powerbuilding"
    compileSdk = 35

    defaultConfig {
        applicationId = "uk.maddog.powerbuilding"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    // A fixed signing key, so every new build installs over the old one
    // and keeps your training log. Keep maddog.keystore with the project.
    signingConfigs {
        create("maddog") {
            storeFile = file("maddog.keystore")
            storePassword = "maddog16"
            keyAlias = "maddog"
            keyPassword = "maddog16"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("maddog")
        }
        debug {
            signingConfig = signingConfigs.getByName("maddog")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
    implementation("androidx.activity:activity-ktx:1.9.3")
}
