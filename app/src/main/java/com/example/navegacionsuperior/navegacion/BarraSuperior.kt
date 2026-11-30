package com.example.navegacionsuperior.navegacion

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.style.TextOverflow

// Barra superior stateless: recibe el título y si se puede volver,
// y avisa con lambdas cuando se pulsa algo
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(
    titulo: String,
    puedeVolver: Boolean,
    onVolver: () -> Unit,
    onBuscar: () -> Unit,
    onAjustes: () -> Unit,
    scrollBehavior: TopAppBarScrollBehavior
) {
    // Estado del menú de tres puntos (menú de desbordamiento)
    var menuAbierto by remember { mutableStateOf(false) }

    // TAREA: cambia TopAppBar por LargeTopAppBar (y el scrollBehavior en PantallaPrincipal)
    TopAppBar(
        // 1) Título: una sola línea, con puntos suspensivos si no cabe
        title = { Text(titulo, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        // 2) Flecha de volver, solo si hay una pantalla anterior
        navigationIcon = {
            if (puedeVolver) {
                IconButton(onClick = onVolver) {
                    // AutoMirrored: la flecha se invierte en idiomas de derecha a izquierda
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            }
        },
        // 3) Acciones: la importante como icono, el resto en el menú
        actions = {
            IconButton(onClick = onBuscar) {
                Icon(Icons.Default.Search, contentDescription = "Buscar")
            }
            // El Box sirve de ancla: el menú aparece debajo del icono
            Box {
                IconButton(onClick = { menuAbierto = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Más opciones")
                }
                DropdownMenu(
                    expanded = menuAbierto,
                    onDismissRequest = { menuAbierto = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Ajustes") },
                        leadingIcon = { Icon(Icons.Default.Settings, contentDescription = null) },
                        onClick = {
                            menuAbierto = false
                            onAjustes()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Acerca de") },
                        leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) },
                        onClick = { menuAbierto = false }
                    )
                    // TAREA: añade aquí la opción «Compartir»
                }
            }
        },
        // 4) Colores del tema
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        // 5) Comportamiento al desplazar el contenido
        scrollBehavior = scrollBehavior
    )
}
