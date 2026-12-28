plugins {
    alias(libs.plugins.multiplatform) apply false
    alias(libs.plugins.android.kmp.library) apply false
    alias(libs.plugins.compose.multiplatform) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.compose.hot.reload) apply false
    alias(libs.plugins.storytale) apply false
    alias(libs.plugins.maven) apply false
}

allprojects {
    group = "com.controlresell"
    version = "0.3.0"
}
