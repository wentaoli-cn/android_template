buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        classpath(libs.stringfog)
        classpath(libs.stringfog.xor)
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
}
