plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.agentrooms.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.agentrooms.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    // One fixed keystore for every build so updates install over the
    // previous version. The workflow generates agentrooms.keystore on
    // the first build and commits it back to this repo; later builds
    // reuse it. Passwords are documented in README (personal app).
    signingConfigs {
        create("release") {
            val ks = rootProject.file("agentrooms.keystore")
            if (ks.exists()) {
                storeFile = ks
                storePassword = "agentrooms123"
                keyAlias = "agentrooms"
                keyPassword = "agentrooms123"
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (rootProject.file("agentrooms.keystore").exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
        debug {
            if (rootProject.file("agentrooms.keystore").exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.9.2")
}
