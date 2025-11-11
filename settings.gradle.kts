// settings.gradle.kts

// Define dónde Gradle busca los PLUGINS (como el de Android y Kotlin)
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

// Define dónde Gradle busca las LIBRERÍAS (como Retrofit, Coil, etc.)
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Examen"
include(":app") // <-- ¡LA LÍNEA MÁS IMPORTANTE! Asegúrate de que está presente.
