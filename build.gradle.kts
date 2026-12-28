buildscript {
    dependencies {
        // The Android Gradle plugin pulls in vulnerable versions of these libraries.
        constraints {
            classpath(libs.bouncycastle.bcpkix)
            classpath(libs.bouncycastle.bcprov)
            classpath(libs.bouncycastle.bcutil)
            classpath(libs.commons.lang3)
            classpath(libs.guava)
            classpath(libs.httpclient)
            classpath(libs.jdom2)
            classpath(libs.jose4j)
        }
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.androidx.room) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.spotless)
}

spotless {
    kotlin {
        target("**/*.kt")
        targetExclude("**/build/**")
        ktlint(libs.versions.ktlint.get())
    }
    kotlinGradle {
        target("**/*.gradle.kts")
        targetExclude("**/build/**")
        ktlint(libs.versions.ktlint.get())
    }
}
