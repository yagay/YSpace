plugins {
    id("com.android.application")
}

val ciArm64Only = providers.gradleProperty("ciArm64Only").orNull == "true"

android {
    namespace = "com.yagay.YSpace"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.yagay.YSpace"
        minSdk = 28
        targetSdk = 36
        versionCode = 3
        versionName = "0.3.0"

        if (ciArm64Only) {
            ndk {
                abiFilters.clear()
                abiFilters += "arm64-v8a"
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    packaging {
        resources {
            excludes += setOf("META-INF/DEPENDENCIES", "META-INF/LICENSE*", "META-INF/NOTICE*")
        }
    }
}

dependencies {
    compileOnly("io.github.libxposed:api:102.0.0")
    implementation("io.github.libxposed:service:101.0.0")
}

// Shared independent-app runtime (locked YCommon source, existing app identity retained).
apply(from = rootProject.file("gradle/ycommon-runtime.gradle"))
