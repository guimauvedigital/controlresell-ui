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

allprojects {
    group = "com.controlresell"
    // Base version, the one published to Maven Central. The private pkg registry gets "<base>-dev.<yyyyMMddHHmm>" (UTC)
    // when -PpkgDev is passed, so that development versions never collide with a Central release or with each other.
    val baseVersion = "0.3.0"
    version = if (providers.gradleProperty("pkgDev").isPresent) {
        "$baseVersion-dev.${java.time.LocalDateTime.now(java.time.ZoneOffset.UTC).format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmm"))}"
    } else {
        baseVersion
    }
}
