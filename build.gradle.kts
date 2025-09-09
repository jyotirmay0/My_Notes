// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    id("com.android.application") version "8.5.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
    id("com.google.devtools.ksp") version "2.0.21-1.0.27" apply false
}

buildscript {
    dependencies {
        // ✅ Use only ONE version of Safe Args (latest stable)
        classpath("androidx.navigation:navigation-safe-args-gradle-plugin:2.9.0")
    }
}



