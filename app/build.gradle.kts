plugins {
    id("com.android.application")
}

android {
    namespace = "nz.loosecannon.biggame"
    compileSdk = 34

    defaultConfig {
        applicationId = "nz.loosecannon.biggame"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // signed with the debug key so the APK installs straight onto your phone
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // the game file is big: keep it uncompressed so it loads fast
    androidResources {
        noCompress += listOf("html")
    }
}
