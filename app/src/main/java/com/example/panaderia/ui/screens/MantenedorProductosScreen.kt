package com.example.panaderia.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.rememberDismissState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.panaderia.ui.theme.RosaSuave
import com.example.panaderia.viewmodel.MantenedorProductosViewModel

@OptIn(ExperimentalMaterialApi::class, ExperimentalMaterial3Api::class)
@Composable
fun MantenedorProductosScreen(
    viewModel: MantenedorProductosViewModel = viewModel()
) {
    val productos by viewModel.productos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    var showEditDialog by remember { mutableStateOf(false) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var productoToEdit by remember { mutableStateOf<Producto?>(null) }

    LaunchedEffect(Unit) {
        viewModel.cargarProductos()
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showCreateDialog = true },
                containerColor = CafePastel,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Producto")
            }
        },
        containerColor = CremaPastel
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Mantenedor de Productos",
                style = MaterialTheme.typography.headlineMedium,
                color = Chocolate,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = RosaSuave)
                    }
                }
                error != null -> {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = RosaSuave.copy(alpha = 0.3f))
                    ) {
                        Text(
                            text = "Error: $error",
                            color = Chocolate,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
                productos.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No hay productos disponibles",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Chocolate.copy(alpha = 0.6f)
                        )
                    }
                }
                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = productos,
                            key = { it.codigo }
                        ) { producto ->
                            val dismissState = rememberDismissState(
                                confirmStateChange = {
                                    when (it) {
                                        DismissValue.DismissedToEnd -> {
                                            // Editar
                                            productoToEdit = producto
                                            showEditDialog = true
                                            false
                                        }
                                        DismissValue.DismissedToStart -> {
                                            // Eliminar
                                            viewModel.eliminarProducto(producto.id)
                                            true
                                        }
                                        else -> false
                                    }
                                }
                            )

                            SwipeToDismiss(
                                state = dismissState,
                                directions = setOf(DismissDirection.StartToEnd, DismissDirection.EndToStart),
                                background = {
                                    val direction = dismissState.dismissDirection ?: return@SwipeToDismiss
                                    val color by animateColorAsState(
                                        when (dismissState.targetValue) {
                                            DismissValue.Default -> CremaPastel
                                            DismissValue.DismissedToEnd -> CafePastel.copy(alpha = 0.7f)
                                            DismissValue.DismissedToStart -> Color(0xFFFF6B6B)
                                        },
                                        label = "color"
                                    )
                                    val alignment = when (direction) {
                                        DismissDirection.StartToEnd -> Alignment.CenterStart
                                        DismissDirection.EndToStart -> Alignment.CenterEnd
                                    }
                                    val icon = when (direction) {
                                        DismissDirection.StartToEnd -> Icons.Default.Edit
                                        DismissDirection.EndToStart -> Icons.Default.Delete
                                    }
                                    val text = when (direction) {
                                        DismissDirection.StartToEnd -> "Editar"
                                        DismissDirection.EndToStart -> "Eliminar"
                                    }

                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(color, RoundedCornerShape(12.dp))
                                            .padding(horizontal = 20.dp),
                                        contentAlignment = alignment
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                imageVector = icon,
                                                contentDescription = text,
                                                tint = Color.White
                                            )
                                            Text(
                                                text = text,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                },
                                dismissContent = {
                                    ProductoMantenedorCard(producto)
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // Diálogo de edición
    if (showEditDialog && productoToEdit != null) {
        ProductoEditDialog(
            producto = productoToEdit!!,
            onDismiss = { showEditDialog = false },
            onConfirm = { productoEditado ->
                viewModel.actualizarProducto(productoEditado)
                showEditDialog = false
            }
        )
    }

    // Diálogo de creación
    if (showCreateDialog) {
        ProductoCreateDialog(
            onDismiss = { showCreateDialog = false },
            onConfirm = { nuevoProducto ->
                viewModel.crearProducto(nuevoProducto)
                showCreateDialog = false
            }
        )
    }
}

@Composable
fun ProductoMantenedorCard(producto: Producto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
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
                shape = RoundedCornerShape(8.dp),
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
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CafePastel),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "$${producto.precio ?: 0.0}",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                    if (producto.stock != null) {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (producto.stock > 10) Color(0xFF4CAF50) else Color(0xFFFF9800)
                            ),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "Stock: ${producto.stock}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProductoEditDialog(
    producto: Producto,
    onDismiss: () -> Unit,
    onConfirm: (Producto) -> Unit
) {
    var nombre by remember { mutableStateOf(producto.nombre) }
    var precio by remember { mutableStateOf(producto.precio?.toString() ?: "") }
    var stock by remember { mutableStateOf(producto.stock?.toString() ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Editar Producto", color = Chocolate, fontWeight = FontWeight.Bold)
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaSuave,
                        focusedLabelColor = RosaSuave
                    )
                )
                OutlinedTextField(
                    value = precio,
                    onValueChange = { precio = it },
                    label = { Text("Precio") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaSuave,
                        focusedLabelColor = RosaSuave
                    )
                )
                OutlinedTextField(
                    value = stock,
                    onValueChange = { stock = it },
                    label = { Text("Stock") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaSuave,
                        focusedLabelColor = RosaSuave
                    )
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(
                        producto.copy(
                            nombre = nombre,
                            precio = precio.toDoubleOrNull(),
                            stock = stock.toIntOrNull()
                        )
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = CafePastel)
            ) {
                Text("Guardar", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = Chocolate)
            }
        },
        containerColor = CremaPastel
    )
}

@Composable
fun ProductoCreateDialog(
    onDismiss: () -> Unit,
    onConfirm: (Producto) -> Unit
) {
    var codigo by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Crear Producto", color = Chocolate, fontWeight = FontWeight.Bold)
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = codigo,
                    onValueChange = { codigo = it },
                    label = { Text("Código") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaSuave,
                        focusedLabelColor = RosaSuave
                    )
                )
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaSuave,
                        focusedLabelColor = RosaSuave
                    )
                )
                OutlinedTextField(
                    value = precio,
                    onValueChange = { precio = it },
                    label = { Text("Precio") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaSuave,
                        focusedLabelColor = RosaSuave
                    )
                )
                OutlinedTextField(
                    value = stock,
                    onValueChange = { stock = it },
                    label = { Text("Stock") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaSuave,
                        focusedLabelColor = RosaSuave
                    )
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (codigo.isNotBlank() && nombre.isNotBlank()) {
                        onConfirm(
                            Producto(
                                id = 0,
                                codigo = codigo,
                                nombre = nombre,
                                precio = precio.toDoubleOrNull(),
                                stock = stock.toIntOrNull(),
                                imagen = null,
                                descripcion = null,
                                categoria = null,
                                tipoProducto = null
                            )
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = CafePastel)
            ) {
                Text("Crear", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = Chocolate)
            }
        },
        containerColor = CremaPastel
    )
}
