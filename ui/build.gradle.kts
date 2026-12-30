import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.hot.reload)
    alias(libs.plugins.storytale)
    alias(libs.plugins.maven)
    alias(libs.plugins.pkg)
}

// Publishing (run by hand, never from CI):
//
// - Development, on a branch or a pull request: `./gradlew publishToMavenLocal -PpkgDev`.
//   Consume it with `mavenLocal()`. Nothing goes to the pkg registry from a branch.
// - Private registry pkg (https://pkg.guimauve.digital/maven2), ONLY from `main` once everything is merged:
//   `./gradlew publishAllPublicationsToPkgRepository -PpkgDev`
//   publishes every target as `com.controlresell:ui:<base>-dev.<yyyyMMddHHmm>` (UTC).
//   Credentials: the pkgUsername / pkgPassword Gradle properties, else PKG_USERNAME / PKG_PASSWORD.
// - Maven Central, about once a month: `./gradlew publishAndReleaseToMavenCentral` (without -PpkgDev, base version).
mavenPublishing {
    publishing {
        repositories {
            pkg(project)
        }
    }
    publishToMavenCentral()
    signAllPublications()
    pom {
        name.set("controlresell-ui")
        description.set("Shared UI components for ControlResell.")
        url.set("https://github.com/controlresell/ui")

        licenses {
            license {
                name.set("Apache 2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }
        developers {
            developer {
                id.set("NathanFallet")
                name.set("Nathan Fallet")
                email.set("contact@nathanfallet.me")
                url.set("https://www.nathanfallet.me")
            }
        }
        scm {
            url.set("https://github.com/controlresell/ui.git")
        }
    }
}

kotlin {
    jvmToolchain(21)

    android {
        namespace = "com.controlresell.ui"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        androidResources {
            enable = true
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ControlResellUI"
            isStatic = true
            binaryOption("bundleId", "com.controlresell.ui")
        }
    }

    jvm("desktop")

    js {
        browser()
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    // Explicit: the Storytale plugin adds dependsOn edges, which otherwise turn the default hierarchy off.
    applyDefaultHierarchyTemplate()

    sourceSets {
        all {
            languageSettings {
                optIn("org.jetbrains.compose.resources.ExperimentalResourceApi")
            }
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.ui)
            implementation(libs.compose.foundation)
            implementation(libs.compose.components.resources)

            api(libs.phosphor.icon)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        // Semantics tests: Compose UI test on the desktop target, with the Skiko runtime of the machine.
        val desktopTest by getting {
            dependencies {
                implementation(libs.compose.ui.test)
                implementation(compose.desktop.currentOs)
            }
        }
    }
}

compose.resources {
    publicResClass = true
    packageOfResClass = "com.controlresell.ui"
}
