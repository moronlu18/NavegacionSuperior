package com.example.navegacionsuperior

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.navegacionsuperior.navegacion.PantallaPrincipal
import com.example.navegacionsuperior.ui.theme.NavegacionSuperiorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // La app dibuja detrás de las barras del sistema; la TopAppBar deja el hueco de la barra de estado
        enableEdgeToEdge()
        setContent {
            NavegacionSuperiorTheme {
                PantallaPrincipal()
            }
        }
    }
}
