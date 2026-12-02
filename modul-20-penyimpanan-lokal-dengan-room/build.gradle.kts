// Top-level build file. Plugin dideklarasikan di sini agar dapat dipakai modul `app`.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false
}
