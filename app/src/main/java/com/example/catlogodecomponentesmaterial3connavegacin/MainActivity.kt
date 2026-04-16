package com.example.catlogodecomponentesmaterial3connavegacin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.catlogodecomponentesmaterial3connavegacin.navigation.AppNavigation
import com.example.catlogodecomponentesmaterial3connavegacin.ui.theme.CatálogoDeComponentesMaterial3ConNavegaciónTheme

/**
 * Actividad principal que inicia la aplicación y carga la navegación.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CatálogoDeComponentesMaterial3ConNavegaciónTheme {
                // Iniciamos el sistema de navegación
                AppNavigation()
            }
        }
    }
}
