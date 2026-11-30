package com.example.navegacionsuperior.navegacion

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.navegacionsuperior.ui.theme.NavegacionSuperiorTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal() {
    val navController = rememberNavController()
    // La barra se oculta al bajar por la lista y reaparece al subir
    // TAREA: con LargeTopAppBar, usa exitUntilCollapsedScrollBehavior()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    // Se observa la pila: al navegar cambian el título y la flecha de volver
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route
    val puedeVolver = entradaActual != null && navController.previousBackStackEntry != null

    Scaffold(
        // Conecta el desplazamiento del contenido con la barra superior
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            BarraSuperior(
                titulo = if (rutaActual == "ajustes") "Ajustes" else "Mis notas",
                puedeVolver = puedeVolver,
                onVolver = { navController.navigateUp() },
                onBuscar = { /* Aquí se abriría la búsqueda */ },
                onAjustes = { navController.navigate("ajustes") { launchSingleTop = true } },
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->
        // innerPadding evita que la barra tape el contenido
        NavHost(
            navController = navController,
            startDestination = "lista",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("lista") {
                // Lista larga para probar el desplazamiento de la barra
                LazyColumn {
                    items(50) { i ->
                        ListItem(headlineContent = { Text("Nota ${i + 1}") })
                    }
                }
            }
            composable("ajustes") {
                Text(
                    text = "Ajustes",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.fillMaxSize().wrapContentSize()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPrincipalPreview() {
    NavegacionSuperiorTheme {
        PantallaPrincipal()
    }
}
