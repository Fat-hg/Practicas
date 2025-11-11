// build.gradle.kts (Proyecto)

plugins {
    // Plugin de Android para Gradle (AGP)
    id("com.android.application") version "8.4.2" apply false

    // Plugin de Kotlin para Android
    id("org.jetbrains.kotlin.android") version "1.9.23" apply false

    // Plugin KSP (si lo usas para librerías como Room o Moshi)
    // Su versión DEBE coincidir con la de Kotlin.
    id("com.google.devtools.ksp") version "1.9.23-1.0.19" apply false
}
