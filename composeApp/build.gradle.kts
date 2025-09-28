import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.gradle.api.artifacts.dsl.DependencyHandler

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinx.serialization)
    id("org.jlleitschuh.gradle.ktlint") version "12.1.0"
    id("com.google.gms.google-services") version "4.4.0"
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

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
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
            
            // Firebase Android SDK
            implementation("com.google.firebase:firebase-auth-ktx:23.0.0")
            implementation("com.google.firebase:firebase-firestore-ktx:25.0.0")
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
            
            // Firebase will be implemented with expect/actual for each platform
        }

        iosMain.dependencies {
            implementation(libs.ktor.server.core)
            implementation(libs.ktor.server.content.negotiation)
            implementation(libs.ktor.server.cors)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.darwin)
            
            // Firebase iOS SDK will be added through Swift Package Manager in Xcode
            // No Gradle dependencies needed for iOS Firebase SDK
        }

        wasmJsMain.dependencies {
            implementation(libs.ktor.client.js)
            // Firebase Web SDK dependencies
            implementation(npm("firebase", "10.7.1"))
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
