import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.gradle.api.artifacts.dsl.DependencyHandler

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinx.serialization)
    id("org.jetbrains.kotlin.native.cocoapods")
    id("org.jlleitschuh.gradle.ktlint") version "13.1.0"
    id("com.google.gms.google-services") version "4.4.3"
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    // ✅ Add this block
    cocoapods {
        // ✅ REQUIRED
        version = "1.0.0"
        summary = "Shared logic for Android and iOS"
        homepage = "https://yourproject.link"

        framework {
            baseName = "ComposeApp"
        }

        // ✅ Firebase iOS pods
        pod("FirebaseCore")
        pod("FirebaseStorage")
    }


    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.ktor.server.core)
            implementation(libs.ktor.server.netty)
            implementation(libs.ktor.server.content.negotiation)
            implementation(libs.ktor.server.cors)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.okhttp)
            implementation(libs.koin.android)
            implementation("com.google.firebase:firebase-storage-ktx:21.0.2")
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(compose.materialIconsExtended)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kotlinx.datetime)
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.androidx.navigation.compose)
            implementation(libs.multiplatform.settings)
            implementation(libs.multiplatform.settings.no.arg)
            implementation(libs.constraintlayout.compose.multiplatform)

            // GitLive Firebase KMP SDK
            implementation(libs.firebase.auth)
            implementation(libs.firebase.firestore)


            // Coil 3 Multiplatform (image loading)
            implementation(libs.coil3.coil.compose)
            implementation(libs.coil3.coil.network.ktor)

            // Permissions
            implementation(libs.moko.permissions)
            implementation(libs.moko.permissions.compose)
            implementation(libs.moko.permissions.microphone)

            // Audio Recording
            implementation(libs.kmp.record)
            implementation(libs.basic.sound)
            implementation(libs.imagepickerkmp)

            // Media Player
        }

        iosMain.dependencies {
            implementation(libs.ktor.server.core)
            implementation(libs.ktor.server.content.negotiation)
            implementation(libs.ktor.server.cors)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.darwin)
            

        }

    }
}

android {
    namespace = "org.psy.psy"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "/META-INF/INDEX.LIST"
            excludes += "/META-INF/io.netty.versions.properties"
        }
    }

    defaultConfig {
        applicationId = "org.psy.psy"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        // Enable all lint checks
        checkAllWarnings = true
        // Treat warnings as errors in CI/release builds
        warningsAsErrors = false
        // Abort build on lint errors
        abortOnError = true
        // Check for code smells and performance issues
        checkDependencies = true
        // Generate reports
        htmlReport = true
        xmlReport = true
        // Specific checks for code quality
        enable +=
            setOf(
                "UnusedResources",
                "UnusedIds",
                "Performance",
                "Correctness",
                "Security",
                "Usability",
                "Accessibility",
                "Internationalization",
            )
        // Disable specific checks that might be too strict
        disable +=
            setOf(
                "ContentDescription", // Can be handled case by case
                "HardcodedText", // We have proper i18n setup
            )
    }
}

dependencies {
    debugImplementation(compose.uiTooling)
}

// Configure ktlint
ktlint {
    version.set("1.0.1")
    debug.set(false)
    verbose.set(true)
    android.set(true)
    outputToConsole.set(true)
    outputColorName.set("RED")
    ignoreFailures.set(false)
    enableExperimentalRules.set(true)

    filter {
        exclude("**/generated/**")
        exclude("**/build/**")
    }
}

// Configure JavaCompile tasks to avoid --release option conflicts with AGP
tasks.withType<JavaCompile>().configureEach {
    options.release.set(null as Int?)
}

// Add lint and ktlint checks to build process
tasks.named("build") {
    dependsOn("ktlintCheck")
}

// Add pre-commit hook for code quality
tasks.register("installGitHook", Copy::class) {
    from(File(rootProject.rootDir, "scripts/pre-commit"))
    into(File(rootProject.rootDir, ".git/hooks"))
    fileMode = 0b111101101 // 755 in octal
}
