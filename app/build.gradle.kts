
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")


android {

    namespace = "com.example.examen_unidad2" // <-- ¡VERIFICA QUE ESTE SEA TU PAQUETE!
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.examen_unidad2" // <-- Puede ser igual al namespace
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Opciones para asegurar compatibilidad con Java 8
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    // Opciones específicas del compilador de Kotlin
    kotlinOptions {
        jvmTarget = "1.8"
    }

    // Habilita Jetpack Compose en el proyecto
    buildFeatures {
        compose = true
    }

    // Configura la versión del compilador de Compose.
    // La versión "1.5.11" es la correcta para Kotlin "1.9.23".
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.11"
    }

    // Evita errores de duplicados de archivos de licencia
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

// Bloque de dependencias
dependencies {

    // --- Dependencias Fundamentales de Android ---
    implementation(libs.androidx.core.ktx.v1131)
    implementation(libs.androidx.lifecycle.runtime.ktx.v283)
    implementation(libs.androidx.activity.compose.v190)

    // --- Jetpack Compose ---
    // Bill of Materials (BOM): Gestiona las versiones de las librerías de Compose para que sean compatibles.
    implementation(libs.androidx.compose.bom.v20240600)
    // Componentes de UI (Button, Text, etc.)
    implementation(libs.androidx.ui)
    // Gráficos y primitivas de distro
    implementation(libs.androidx.ui.graphics)
    // Herramientas para previsualización en Android Studio
    implementation(libs.androidx.ui.tooling.preview)
    // Componentes de Material Design 3 (Scaffold, TopAppBar, etc.)
    implementation(libs.androidx.material3)
    // Librería para los íconos de Material (Icons.Default.ArrowBack, etc.)
    implementation(libs.androidx.compose.material.icons.extended.android)

    // --- Navegación en Compose ---
    implementation(libs.androidx.navigation.compose)

    // --- Jetpack DataStore (para guardar datos como lo estabas haciendo) ---
    implementation(libs.androidx.datastore.preferences)


    // --- Dependencias para Pruebas (Testing) ---
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit.v121)
    androidTestImplementation(libs.androidx.espresso.core.v361)
    // Pruebas específicas para UI en Compose
    androidTestImplementation(libs.androidx.compose.bom.v20251100)
    androidTestImplementation(libs.androidx.ui.test.junit4)
    // Herramientas para depuración de UI en Compose
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
