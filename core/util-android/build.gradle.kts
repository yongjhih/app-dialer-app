plugins {
    id("com.android.library")
    alias(libs.plugins.jetbrainsKotlinAndroid)
    `maven-publish`
}

android {
    namespace = "com.github.yongjhih.appdialer.core.util.android"
    compileSdk = 34

    defaultConfig {
        minSdk = 21
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:util"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.kotlin.logging)
    implementation("com.github.RePropertyX.RePropertyX:repropertyx-android:1.0.0")
    implementation("com.github.RePropertyX.RePropertyX:repropertyx:1.0.0")
}

publishing {
    publications {
        register<MavenPublication>("release") {
            groupId = "com.github.yongjhih.app-dialer-app"
            artifactId = "core-util-android"
            version = "1.0.0"
            afterEvaluate {
                from(components["release"])
            }
        }
    }
}
