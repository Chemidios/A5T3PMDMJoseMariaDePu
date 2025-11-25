package com.example.camisasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.camisasapp.navigation.AppNavigation
import com.example.camisasapp.ui.theme.CamisasAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint // ¡MUY IMPORTANTE para que Hilt pueda inyectar dependencias aquí!
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent es donde defines la interfaz de tu pantalla
        setContent {
            // 1. Aplicas el tema general de tu app (colores, fuentes...)
            CamisasAppTheme {
                // 2. Surface es un contenedor básico de Material Design
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 3. Aquí llamas a tu sistema de navegación, que decidirá qué pantalla mostrar (Login o Camisas)
                    AppNavigation()
                }
            }
        }
    }
}
