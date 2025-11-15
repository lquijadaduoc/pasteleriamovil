package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.ui.theme.*
import com.example.panaderia.viewmodel.ProductoViewModel
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductoDetalleScreen(
    productoId: String,
    viewModel: ProductoViewModel = viewModel(),
    carritoViewModel: com.example.panaderia.viewmodel.CarritoViewModel = viewModel(),
    onNavigateBack: () -> Unit = {}
) {
    val producto by viewModel.producto.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(productoId) {
        viewModel.cargarProductoPorCodigo(productoId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = producto?.nombre ?: "Detalle del Producto",
                        color = Chocolate
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = Chocolate
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CremaPastel
                )
            )
        },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(color = Chocolate)
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Cargando producto...",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MarronOscuro
                            )
                        }
                    }
                }
                error != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(32.dp)
                        ) {
                            Text(
                                text = "❌",
                                style = MaterialTheme.typography.displayLarge
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = error ?: "Error desconocido",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.error,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Código buscado: $productoId",
                                style = MaterialTheme.typography.bodyMedium,
                                color = GrisClaro,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
                producto != null -> {
                    val prod = producto!!
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    ) {
                        // Card principal del producto
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(6.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Emoji grande del producto
                                Box(
                                    modifier = Modifier
                                        .size(150.dp)
                                        .background(
                                            color = RosaSuave,
                                            shape = RoundedCornerShape(20.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = prod.imagenUrl ?: "🍰",
                                        style = MaterialTheme.typography.displayLarge.copy(
                                            fontSize = MaterialTheme.typography.displayLarge.fontSize * 1.5f
                                        )
                                    )
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // Código del producto
                                Text(
                                    text = "Código: ${prod.codigo ?: "Sin código"}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = GrisClaro
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                // Nombre del producto
                                Text(
                                    text = prod.nombre ?: "Sin nombre",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Chocolate,
                                    textAlign = TextAlign.Center
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                // Precio
                                val formatoPrecio = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = DoradoSuave,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                ) {
                                    Text(
                                        text = formatoPrecio.format(prod.precio ?: 0.0),
                                        style = MaterialTheme.typography.headlineLarge,
                                        color = Chocolate,
                                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Descripción del producto
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp)
                            ) {
                                Text(
                                    text = "Descripción",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Chocolate
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = prod.descripcion ?: "Sin descripción disponible",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MarronOscuro
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Detalles adicionales
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp)
                            ) {
                                Text(
                                    text = "Detalles del Producto",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Chocolate
                                )
                                Spacer(modifier = Modifier.height(12.dp))

                                DetalleRow("Tipo", prod.tipo?.name?.lowercase()?.replaceFirstChar { it.uppercase() } ?: "Sin tipo")
                                prod.tamano?.let {
                                    DetalleRow("Tamaño", it.name.lowercase().replaceFirstChar { it.uppercase() })
                                }
                                prod.forma?.let {
                                    DetalleRow("Forma", it.name.lowercase().replaceFirstChar { it.uppercase() })
                                }
                                DetalleRow(
                                    "Personalización",
                                    if (prod.permitePersonalizacion == true) "Disponible ✓" else "No disponible"
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Botón de agregar al carrito
                        Button(
                            onClick = {
                                producto?.let {
                                    carritoViewModel.agregarProducto(it)
                                    scope.launch {
                                        snackbarHostState.showSnackbar(
                                            message = "✓ ${it.nombre} agregado al carrito",
                                            duration = SnackbarDuration.Short
                                        )
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Chocolate,
                                contentColor = CremaPastel
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Agregar al carrito",
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Agregar al Carrito",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
                else -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(32.dp)
                        ) {
                            Text(
                                text = "🔍",
                                style = MaterialTheme.typography.displayLarge
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Producto no encontrado",
                                style = MaterialTheme.typography.titleLarge,
                                color = GrisClaro,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetalleRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyMedium,
            color = GrisClaro
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = MarronOscuro
        )
    }
}
