import com.android.build.api.dsl.ApplicationBuildType
import com.android.build.gradle.internal.dsl.BaseAppModuleExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.googleGms)
    kotlin("plugin.serialization") version "2.1.0"
}

fun ApplicationBuildType.configureDefault(app: BaseAppModuleExtension) {
    signingConfig = app.signingConfigs.getByName("debug")
    isMinifyEnabled = true
    isShrinkResources = true
    proguardFiles(
        app.getDefaultProguardFile("proguard-android-optimize.txt"),
        "proguard-rules.pro"
    )
}

android {
    namespace = "com.ryccoatika.secureapikey"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.ryccoatika.secureapikey"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        create("buildConfigField") {
            configureDefault(this@android)

            buildConfigField("String", "API_KEY", "\"${property("API_KEY")}\"")
            buildConfigField("String", "BASE_URL", "\"${property("BASE_URL")}\"")
            buildConfigField("String", "WEATHER_ENDPOINT", "\"${property("WEATHER_ENDPOINT")}\"")
        }
        create("plain") {
            configureDefault(this@android)
        }
        create("encrypted") {
            configureDefault(this@android)
        }
        create("plainJni") {
            configureDefault(this@android)
            @Suppress("UnstableApiUsage")
            externalNativeBuild {
                cmake {
                    arguments += "-DBUILD_TYPE=plainJni"
                }
            }
        }
        create("encryptedJni") {
            configureDefault(this@android)

            @Suppress("UnstableApiUsage")
            externalNativeBuild {
                cmake {
                    arguments += "-DBUILD_TYPE=encryptedJni"
                }
            }
        }
        create("remoteConfig") {
            configureDefault(this@android)
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    tasks.withType<KotlinCompile> {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    externalNativeBuild {
        cmake {
            path = file("src/cpp/CMakeLists.txt")
            version = "4.1.1"
        }
        ndkVersion = "28.2.13676358"
    }
}

androidComponents {
    beforeVariants { variant ->
        if (variant.buildType in listOf("release", "debug")) {
            variant.enable = false
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.material3)

    implementation(libs.ktor.clientCio)
    implementation(libs.ktor.serializationJson)
    implementation(libs.ktor.contentNegotiation)

    "remoteConfigImplementation"(libs.firebase.remoteConfig)
}