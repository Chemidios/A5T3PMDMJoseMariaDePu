kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt.android)
    id("com.google.gms.google-services")
    id("kotlin-kapt")
}

android {
    namespace = "com.example.camisasapp"
    // Usa una versión de SDK que exista. 34 es la actual.
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.camisasapp"
        minSdk = 24
        targetSdk = 34 // Usa la misma que compileSdk
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // --- BOMs (Bill of Materials) ---
    // Elige UNA BoM de Firebase (la más reciente) y una para Compose.
    implementation(platform("com.google.firebase:firebase-bom:33.1.0")) // O la versión que prefieras
    implementation(platform("androidx.compose:compose-bom:2024.05.00"))

    // --- Dependencias de Android y Jetpack Compose ---
    // No es necesario especificar versiones si usas la BoM.
    implementation("androidx.core:core-ktx") // Versión del catálogo de versiones
    implementation("androidx.lifecycle:lifecycle-runtime-ktx") // Versión del catálogo de versiones
    implementation("androidx.activity:activity-compose") // Versión del catálogo de versiones
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.appcompat:appcompat:1.7.0") // Útil si mezclas vistas XML

    // --- Dependencias de la App ---

    // Firebase (la BoM gestiona la versión)
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-analytics")

    // ViewModel y Navegación para Compose
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.1")
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Retrofit (para llamar a tu API)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // Hilt (Inyección de Dependencias)
    implementation("com.google.dagger:hilt-android:2.51.1")
    kapt("com.google.dagger:hilt-compiler:2.51.1")
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    // Íconos extendidos de Material Design
    implementation("androidx.compose.material:material-icons-extended:1.6.7")

    // --- Dependencias de Testing ---
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.05.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
