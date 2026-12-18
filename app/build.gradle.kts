plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.whackamole"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.whackamole"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation("androidx.constraintlayout:constraintlayout:2.2.2")
    implementation(libs.material)
}
