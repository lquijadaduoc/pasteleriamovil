package com.example.panaderia.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.panaderia.ui.components.NavigationDrawerContent
import com.example.panaderia.ui.components.PanaderiaHeader
import com.example.panaderia.ui.screens.CatalogoScreen
import com.example.panaderia.ui.screens.CategoriaProductosScreen
import com.example.panaderia.ui.screens.ContactoScreen
import com.example.panaderia.ui.screens.LandingPageScreen
import com.example.panaderia.ui.screens.LoginScreen
import com.example.panaderia.ui.screens.ProductoDetalleScreen
import com.example.panaderia.ui.screens.RegistroScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PanaderiaNavigation() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Inicio.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            NavigationDrawerContent(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    navController.navigate(route) {
                        // Pop up to the start destination to avoid building up a large stack
                        popUpTo(Screen.Inicio.route) {
                            saveState = true
                        }
                        // Avoid multiple copies of the same destination
                        launchSingleTop = true
                        // Restore state when reselecting a previously selected item
                        restoreState = true
                    }
                },
                onCloseDrawer = {
                    scope.launch {
                        drawerState.close()
                    }
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                PanaderiaHeader(
                    onMenuClick = {
                        scope.launch {
                            drawerState.open()
                        }
                    },
                    onCartClick = {
                        // TODO: Navegar al carrito
                    },
                    showBanner = currentRoute == Screen.Inicio.route
                )
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = Screen.Inicio.route,
                modifier = Modifier.padding(paddingValues)
            ) {
                // Pantalla de Inicio (Landing Page)
                composable(Screen.Inicio.route) {
                    LandingPageScreen()
                }

                // Pantalla de Catálogo
                composable(Screen.Catalogo.route) {
                    CatalogoScreen(
                        onCategoriaClick = { categoriaId ->
                            navController.navigate(Screen.CategoriaProductos.createRoute(categoriaId))
                        }
                    )
                }

                // Pantalla de Productos por Categoría
                composable(
                    route = Screen.CategoriaProductos.route,
                    arguments = listOf(
                        navArgument("categoriaId") { type = NavType.StringType }
                    )
                ) { backStackEntry ->
                    val categoriaId = backStackEntry.arguments?.getString("categoriaId") ?: ""
                    CategoriaProductosScreen(
                        categoriaId = categoriaId,
                        onProductoClick = { productoId ->
                            navController.navigate(Screen.Producto.createRoute(productoId))
                        }
                    )
                }

                // Pantalla de Detalle de Producto
                composable(
                    route = Screen.Producto.route,
                    arguments = listOf(
                        navArgument("productoId") { type = NavType.IntType }
                    )
                ) { backStackEntry ->
                    val productoId = backStackEntry.arguments?.getInt("productoId") ?: 0
                    ProductoDetalleScreen(productoId = productoId)
                }

                // Pantalla de Registro
                composable(Screen.Registro.route) {
                    RegistroScreen()
                }

                // Pantalla de Login
                composable(Screen.Login.route) {
                    LoginScreen(
                        onNavigateToRegistro = {
                            navController.navigate(Screen.Registro.route)
                        }
                    )
                }

                // Pantalla de Contacto
                composable(Screen.Contacto.route) {
                    ContactoScreen()
                }
            }
        }
    }
}
