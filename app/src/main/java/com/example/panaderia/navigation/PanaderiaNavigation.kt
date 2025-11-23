package com.example.panaderia.navigation

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.panaderia.auth.AuthViewModel
import com.example.panaderia.ui.components.NavigationDrawerContent
import com.example.panaderia.ui.components.PanaderiaHeader
import com.example.panaderia.ui.screens.*
import com.example.panaderia.ui.theme.CremaPastel
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.RosaSuave
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PanaderiaNavigation() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Inicio.route

    val authViewModel: AuthViewModel = viewModel()
    val carritoViewModel: com.example.panaderia.viewmodel.CarritoViewModel = viewModel()

    val user by authViewModel.currentUser.collectAsState()
    val role by authViewModel.role.collectAsState()
    val userName by authViewModel.userName.collectAsState()
    val loading by authViewModel.loading.collectAsState()
    val error by authViewModel.error.collectAsState()

    val cantidadCarrito by remember {
        derivedStateOf { carritoViewModel.getCantidadTotal() }
    }

    val context = LocalContext.current
    var showLogoutDialog by remember { mutableStateOf(false) }

    // Launcher para Google Sign-In
    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        try {
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            val account = task.getResult(ApiException::class.java)
            val idToken = account?.idToken
            if (idToken != null) {
                authViewModel.signInWithGoogle(idToken)
            } else {
                Toast.makeText(context, "Google Sign-In no devolvió token", Toast.LENGTH_LONG).show()
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Error Google Sign-In: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
        }
    }

    // Refrescar usuario al iniciar
    LaunchedEffect(Unit) {
        authViewModel.refreshUser()
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            NavigationDrawerContent(
                currentRoute = currentRoute,
                user = user,
                role = role,
                userName = userName,
                cartItemCount = cantidadCarrito,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(Screen.Inicio.route) {
                            inclusive = (route == Screen.Inicio.route)
                            saveState = false
                        }
                        launchSingleTop = true
                        restoreState = false
                    }
                },
                onCloseDrawer = {
                    scope.launch { drawerState.close() }
                },
                onSignOut = {
                    showLogoutDialog = true
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                PanaderiaHeader(
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    },
                    onCartClick = {
                        navController.navigate(Screen.Carrito.route)
                    },
                    showBanner = currentRoute == Screen.Inicio.route,
                    cartItemCount = cantidadCarrito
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
                    LandingPageScreen(
                        onNavigateToCatalogo = { navController.navigate(Screen.Catalogo.route) },
                        onNavigateToProducto = { productoCodigo -> navController.navigate(Screen.Producto.createRoute(productoCodigo)) }
                    )
                }

                // Pantalla de Catálogo
                composable(Screen.Catalogo.route) {
                    CatalogoScreen(
                        onCategoriaClick = { categoriaId -> navController.navigate(Screen.CategoriaProductos.createRoute(categoriaId)) }
                    )
                }

                // Pantalla de Productos por Categoría
                composable(
                    route = Screen.CategoriaProductos.route,
                    arguments = listOf(navArgument("categoriaId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val categoriaId = backStackEntry.arguments?.getString("categoriaId") ?: ""
                    CategoriaProductosScreen(
                        categoriaId = categoriaId,
                        onProductoClick = { productoCodigo -> navController.navigate(Screen.Producto.createRoute(productoCodigo)) }
                    )
                }

                // Pantalla de Detalle de Producto
                composable(
                    route = Screen.Producto.route,
                    arguments = listOf(navArgument("productoId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val productoId = backStackEntry.arguments?.getString("productoId") ?: ""
                    ProductoDetalleScreen(
                        productoId = productoId,
                        carritoViewModel = carritoViewModel
                    )
                }

                // Pantalla de Registro
                composable(Screen.Registro.route) {
                    RegistroScreen(
                        onNavigateToLogin = {
                            navController.navigate(Screen.Login.route) { popUpTo(Screen.Registro.route) { inclusive = true } }
                        },
                        onRegister = { name, email, password, fecha, codigo ->
                            authViewModel.registerWithEmail(name, email, password, fecha, codigo)
                        },
                        loading = loading,
                        error = error
                    )

                    // Navegar automáticamente después del registro exitoso
                    LaunchedEffect(user) {
                        if (user != null && !loading) {
                            authViewModel.refreshUser()
                            navController.navigate(Screen.Inicio.route) {
                                popUpTo(Screen.Registro.route) { inclusive = true }
                            }
                        }
                    }
                }

                // Pantalla de Login
                composable(Screen.Login.route) {
                    val snackbarHostState = remember { SnackbarHostState() }
                    val scope = rememberCoroutineScope()

                    LaunchedEffect(error) {
                        error?.let {
                            if (it.isNotBlank()) {
                                snackbarHostState.showSnackbar(
                                    message = "❌ Error: $it",
                                    duration = SnackbarDuration.Long
                                )
                            }
                        }
                    }

                    Scaffold(
                        snackbarHost = {
                            SnackbarHost(snackbarHostState) { data ->
                                Snackbar(
                                    snackbarData = data,
                                    containerColor = RosaSuave,
                                    contentColor = Chocolate,
                                    actionColor = Chocolate
                                )
                            }
                        },
                        containerColor = CremaPastel
                    ) { paddingValues ->
                        Box(modifier = Modifier.padding(paddingValues)) {
                            LoginScreen(
                                onNavigateToRegistro = { navController.navigate(Screen.Registro.route) },
                                onLogin = { email, password ->
                                    authViewModel.signInWithEmail(email, password)
                                },
                                onGoogleSignIn = {
                                    val res = context.resources
                                    val id = res.getIdentifier("default_web_client_id", "string", context.packageName)
                                    if (id != 0) {
                                        val clientId = res.getString(id)
                                        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                                            .requestIdToken(clientId)
                                            .requestEmail()
                                            .build()
                                        val client = GoogleSignIn.getClient(context, gso)
                                        googleSignInLauncher.launch(client.signInIntent)
                                    } else {
                                        Toast.makeText(context, "Google Sign-In no configurado", Toast.LENGTH_LONG).show()
                                    }
                                },
                                loading = loading,
                                error = error
                            )
                        }
                    }

                    // Navegar automáticamente después del login exitoso
                    LaunchedEffect(user, loading) {
                        val currentUser = user
                        if (currentUser != null && !loading) {
                            authViewModel.refreshUser()
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "✓ Bienvenido ${userName ?: currentUser.email}",
                                    duration = SnackbarDuration.Short
                                )
                            }
                            navController.navigate(Screen.Inicio.route) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                            }
                        }
                    }
                }

                // Pantalla de Contacto
                composable(Screen.Contacto.route) { ContactoScreen() }

                // Pantalla de Carrito
                composable(Screen.Carrito.route) {
                    CarritoScreen(
                        carritoViewModel = carritoViewModel,
                        onNavigateToCheckout = {
                            navController.navigate(Screen.Checkout.route)
                        }
                    )
                }

                // Pantalla de Checkout
                composable(Screen.Checkout.route) {
                    CheckoutScreen(
                        carritoViewModel = carritoViewModel,
                        onNavigateToHome = {
                            navController.navigate(Screen.Inicio.route) {
                                popUpTo(Screen.Inicio.route) { inclusive = true }
                            }
                        }
                    )
                }

                // Pantalla de Mis Pedidos - Nueva con swipe
                composable(Screen.Pedidos.route) {
                    MisPedidosScreen()
                }

                // Pantallas de Administración
                composable(Screen.MantenedorProductos.route) {
                    MantenedorProductosScreen()
                }

                composable(Screen.VentasDirectas.route) {
                    VentasDirectasScreen()
                }

                composable(Screen.GestionPedidos.route) {
                    GestionPedidosScreen()
                }

                composable(Screen.Usuarios.route) {
                    MantenedorUsuariosScreen()
                }

                composable(Screen.Dashboard.route) {
                    DashboardScreen()
                }
            }
        }
    }

    // AlertDialog de despedida al cerrar sesión
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = {
                Text(
                    text = "¡Hasta pronto!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Chocolate
                )
            },
            text = {
                Text(
                    text = "Gracias por visitarnos. Esperamos verte pronto en Pastelería 1000 Sabores.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Chocolate
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showLogoutDialog = false
                        authViewModel.signOut()
                        carritoViewModel.vaciarCarrito()
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.Inicio.route) {
                            popUpTo(0)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Chocolate,
                        contentColor = CremaPastel
                    )
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showLogoutDialog = false }
                ) {
                    Text("Cancelar", color = Chocolate)
                }
            },
            containerColor = CremaPastel,
            tonalElevation = 8.dp
        )
    }
}
