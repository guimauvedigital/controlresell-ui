plugins {
    alias(libs.plugins.multiplatform) apply false
    alias(libs.plugins.android.kmp.library) apply false
    alias(libs.plugins.compose.multiplatform) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.compose.hot.reload) apply false
    alias(libs.plugins.storytale) apply false
    alias(libs.plugins.maven) apply false
    alias(libs.plugins.pkg) apply false
}

// Base version, the one published to Maven Central. The private pkg registry gets "<base>-dev.<yyyyMMddHHmm>" (UTC)
// when -PpkgDev is passed, so that development versions never collide with a Central release or with each other.
val baseVersion = "0.3.0"
val pkgDev = providers.gradleProperty("pkgDev").orNull.let { it != null && it != "false" }
val pkgDevStamp = java.time.LocalDateTime.now(java.time.ZoneOffset.UTC)
    .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmm"))

allprojects {
    group = "com.controlresell"
    version = if (pkgDev) "$baseVersion-dev.$pkgDevStamp" else baseVersion
}

// A development version must never reach Maven Central: a Central release cannot be undone.
gradle.taskGraph.whenReady {
    if (pkgDev && allTasks.any { it.name.contains("MavenCentral") }) {
        throw GradleException("-PpkgDev cannot be combined with a Maven Central task: drop -PpkgDev to publish $baseVersion.")
    }
}
