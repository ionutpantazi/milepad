import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

val localProperties = Properties().apply {
    rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use(::load)
}

fun configuredValue(propertyName: String, environmentName: String): String =
    localProperties.getProperty(propertyName)
        ?: providers.gradleProperty(environmentName).orNull
        ?: System.getenv(environmentName)
        ?: ""

fun String.asBuildConfigString(): String =
    "\"${replace("\\", "\\\\").replace("\"", "\\\"")}\""

val mapboxAccessToken = configuredValue("milepad.mapbox.accessToken", "MILEPAD_MAPBOX_ACCESS_TOKEN")
require(!mapboxAccessToken.startsWith("sk.")) { "Use a public Mapbox token; secret tokens must not be bundled in Android." }

android {
    namespace = "com.example.milepad"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.milepad"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField(
            "String",
            "FIREBASE_API_KEY",
            configuredValue("milepad.firebase.apiKey", "MILEPAD_FIREBASE_API_KEY").asBuildConfigString()
        )
        buildConfigField(
            "String",
            "FIREBASE_APPLICATION_ID",
            configuredValue("milepad.firebase.applicationId", "MILEPAD_FIREBASE_APPLICATION_ID").asBuildConfigString()
        )
        buildConfigField(
            "String",
            "FIREBASE_PROJECT_ID",
            configuredValue("milepad.firebase.projectId", "MILEPAD_FIREBASE_PROJECT_ID").asBuildConfigString()
        )
        buildConfigField(
            "String",
            "MAPBOX_ACCESS_TOKEN",
            mapboxAccessToken.asBuildConfigString()
        )
        buildConfigField(
            "String",
            "BACKEND_BASE_URL",
            (configuredValue("milepad.backend.baseUrl", "MILEPAD_BACKEND_BASE_URL")
                .ifBlank { "http://10.0.2.2:3000/api/" }).asBuildConfigString()
        )
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.play.services)
    implementation(libs.androidx.work.runtime)
    implementation(libs.play.services.location)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}