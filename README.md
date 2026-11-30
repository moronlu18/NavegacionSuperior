# NavegacionSuperior

Ejercicio de la lección **Navegación Superior. Menús** del curso DEINT Jetpack Compose
([apuntes](https://moronlu18.com/wordpress/stm-lessons/tipos-de-menu-en-jetpack-compose/)).

Lista de notas con una barra superior (`TopAppBar`) completa de Material 3: título,
flecha de volver, acciones, menú de tres puntos, colores del tema y comportamiento al desplazar.

## Estructura

| Fichero | Qué contiene |
|---|---|
| `navegacion/BarraSuperior.kt` | `TopAppBar` stateless con sus cinco partes: `title`, `navigationIcon`, `actions`, `colors` y `scrollBehavior` |
| `navegacion/PantallaPrincipal.kt` | `Scaffold` con `nestedScroll`, la barra en `topBar` y un `NavHost` con la lista y los ajustes |
| `ui/theme/Theme.kt` | Tema de Material 3 con color dinámico |

## Qué comprobar

1. Al bajar por la lista la barra se oculta, y vuelve en cuanto subes (`enterAlwaysScrollBehavior`).
2. El menú de tres puntos se abre debajo del icono; *Ajustes* navega a la pantalla de ajustes.
3. En *Ajustes* aparece la flecha de volver y el título cambia; la flecha vuelve a la lista (`navigateUp`).
4. En la lista no hay flecha, porque no hay pantalla anterior en la pila.

## Tarea

1. Cambia la barra por una `LargeTopAppBar` con `exitUntilCollapsedScrollBehavior()`.
2. Añade al menú de tres puntos la opción *Compartir*.
