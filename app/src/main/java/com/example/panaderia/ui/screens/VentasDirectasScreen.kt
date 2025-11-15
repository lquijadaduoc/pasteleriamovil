package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.panaderia.data.model.Producto
import com.example.panaderia.ui.theme.CafePastel
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.CremaPastel
import com.example.panaderia.viewmodel.VentasDirectasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VentasDirectasScreen(
    viewModel: VentasDirectasViewModel = viewModel()
) {
    val productos by viewModel.productos.collectAsState()
    val carrito by viewModel.carrito.collectAsState()
    val total by viewModel.total.collectAsState()
    val totalVentaRealizada by viewModel.totalVentaRealizada.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val ventaExitosa by viewModel.ventaExitosa.collectAsState()
    val error by viewModel.error.collectAsState()
    val numeroVenta by viewModel.numeroVenta.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var clienteNombre by remember { mutableStateOf("") }
    var mostrarCarrito by remember { mutableStateOf(false) }
    var metodoPago by remember { mutableStateOf("EFECTIVO") }

    LaunchedEffect(Unit) {
        viewModel.cargarProductos()
    }

    LaunchedEffect(ventaExitosa) {
        if (ventaExitosa) {
            clienteNombre = ""
            searchQuery = ""
            mostrarCarrito = false
            kotlinx.coroutines.delay(3000)
            viewModel.resetVenta()
        }
    }

    Scaffold(
        containerColor = CremaPastel,
        bottomBar = {
            if (carrito.isNotEmpty() && !mostrarCarrito && !ventaExitosa) {
                BottomAppBar(
                    containerColor = CafePastel,
                    contentColor = Color.White
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "${carrito.size} productos",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White
                            )
                            Text(
                                text = "Total: $$total",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Button(
                            onClick = { mostrarCarrito = true },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = CafePastel)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Ver Carrito", color = CafePastel, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        if (mostrarCarrito) {
            CarritoView(
                carrito = carrito,
                total = total,
                clienteNombre = clienteNombre,
                metodoPago = metodoPago,
                onClienteChange = { clienteNombre = it },
                onMetodoPagoChange = { metodoPago = it },
                onCerrar = { mostrarCarrito = false },
                onIncrementar = { viewModel.incrementarCantidad(it) },
                onDecrementar = { viewModel.decrementarCantidad(it) },
                onConfirmar = {
                    viewModel.registrarVenta(clienteNombre, metodoPago)
                },
                error = error,
                modifier = Modifier.padding(paddingValues)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                // Header
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = CafePastel),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "🏪 Punto de Venta",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Selecciona productos para la venta",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (ventaExitosa) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF4CAF50)),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Éxito",
                                tint = Color.White,
                                modifier = Modifier.size(80.dp)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "¡Venta Registrada!",
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            if (numeroVenta != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "N° $numeroVenta",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Total: $$totalVentaRealizada",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                } else {
                    // Búsqueda
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = {
                            searchQuery = it
                            viewModel.buscarProductos(it)
                        },
                        label = { Text("Buscar producto...") },
                        leadingIcon = {
                            Icon(Icons.Default.Search, contentDescription = "Buscar", tint = CafePastel)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CafePastel,
                            focusedLabelColor = CafePastel,
                            cursorColor = CafePastel
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (isLoading) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = CafePastel)
                        }
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(productos) { producto ->
                                ProductoVentaCardMobile(
                                    producto = producto,
                                    onAgregar = { viewModel.agregarAlCarrito(producto) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProductoVentaCardMobile(
    producto: Producto,
    onAgregar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Imagen del producto
            Card(
                modifier = Modifier.size(80.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = CremaPastel)
            ) {
                AsyncImage(
                    model = producto.imagen ?: producto.imagenUrl,
                    contentDescription = producto.nombre,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Código: ${producto.codigo}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Chocolate.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "$${producto.precio ?: 0.0}",
                    style = MaterialTheme.typography.titleLarge,
                    color = CafePastel,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = onAgregar,
                colors = ButtonDefaults.buttonColors(containerColor = CafePastel),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar",
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
fun CarritoView(
    carrito: List<com.example.panaderia.viewmodel.VentaItemCarrito>,
    total: Double,
    clienteNombre: String,
    metodoPago: String,
    onClienteChange: (String) -> Unit,
    onMetodoPagoChange: (String) -> Unit,
    onCerrar: () -> Unit,
    onIncrementar: (Int) -> Unit,
    onDecrementar: (Int) -> Unit,
    onConfirmar: () -> Unit,
    error: String?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CremaPastel)
            .padding(16.dp)
    ) {
        // Header del carrito
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = CafePastel),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "🛒 Carrito",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${carrito.size} productos",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
                TextButton(onClick = onCerrar) {
                    Text("Volver", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista del carrito
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(carrito) { item ->
                CarritoItemCard(
                    item = item,
                    onIncrementar = { onIncrementar(item.producto.id) },
                    onDecrementar = { onDecrementar(item.producto.id) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Total y confirmación
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Total:",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Chocolate
                    )
                    Text(
                        text = "$$total",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = CafePastel
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = clienteNombre,
                    onValueChange = onClienteChange,
                    label = { Text("Nombre del cliente (opcional)") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CafePastel,
                        focusedLabelColor = CafePastel
                    ),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Selector de método de pago
                Text(
                    text = "Método de Pago:",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("EFECTIVO", "TARJETA_CREDITO", "TARJETA_DEBITO", "TRANSFERENCIA").forEach { metodo ->
                        FilterChip(
                            selected = metodoPago == metodo,
                            onClick = { onMetodoPagoChange(metodo) },
                            label = {
                                Text(
                                    text = when(metodo) {
                                        "EFECTIVO" -> "💵 Efectivo"
                                        "TARJETA_CREDITO" -> "💳 Crédito"
                                        "TARJETA_DEBITO" -> "💳 Débito"
                                        "TRANSFERENCIA" -> "📱 Transferencia"
                                        else -> metodo
                                    },
                                    style = MaterialTheme.typography.bodySmall
                                )
                            },
                            modifier = Modifier.weight(1f),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = CafePastel,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onConfirmar,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Confirmar Venta",
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (error != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
fun CarritoItemCard(
    item: com.example.panaderia.viewmodel.VentaItemCarrito,
    onIncrementar: () -> Unit,
    onDecrementar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Imagen
            Card(
                modifier = Modifier.size(60.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = CremaPastel)
            ) {
                AsyncImage(
                    model = item.producto.imagen ?: item.producto.imagenUrl,
                    contentDescription = item.producto.nombre,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.producto.nombre,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$${item.producto.precio ?: 0.0}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Chocolate.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Subtotal: $${(item.producto.precio ?: 0.0) * item.cantidad}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = CafePastel
                )
            }

            // Controles de cantidad
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onDecrementar,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = CremaPastel
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = "Disminuir",
                        tint = Chocolate
                    )
                }
                Card(
                    colors = CardDefaults.cardColors(containerColor = CafePastel),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "${item.cantidad}",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                IconButton(
                    onClick = onIncrementar,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = CafePastel
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Aumentar",
                        tint = Color.White
                    )
                }
            }
        }
    }
}
