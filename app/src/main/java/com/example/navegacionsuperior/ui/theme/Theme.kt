package com.example.navegacionsuperior.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// Esquemas de colores para cuando no hay color dinámico
private val EsquemaOscuro = darkColorScheme(
    primary = Color(0xFFB4C5FF),
    secondary = Color(0xFFC0C6DC),
    tertiary = Color(0xFFE0BBDD)
)

private val EsquemaClaro = lightColorScheme(
    primary = Color(0xFF4A5C92),
    secondary = Color(0xFF585E71),
    tertiary = Color(0xFF735470)
)

@Composable
fun NavegacionSuperiorTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // El color dinámico (colores del fondo de pantalla) solo existe desde Android 12
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    // Se elige el esquema: dinámico (Android 12+), oscuro o claro
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> EsquemaOscuro
        else -> EsquemaClaro
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
