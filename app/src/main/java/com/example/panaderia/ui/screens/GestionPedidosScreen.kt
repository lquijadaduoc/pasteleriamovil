package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.data.model.PedidoData
import com.example.panaderia.ui.theme.CafePastel
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.CremaPastel
import com.example.panaderia.ui.theme.RosaSuave
import com.example.panaderia.viewmodel.GestionPedidosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestionPedidosScreen(
    viewModel: GestionPedidosViewModel = viewModel()
) {
    val pedidos by viewModel.pedidos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val successMessage by viewModel.successMessage.collectAsState()

    var pedidoSeleccionado by remember { mutableStateOf<PedidoData?>(null) }
    var mostrarDialogoEstado by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.cargarTodosPedidos()
    }

    // Snackbar para mensajes
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(error, successMessage) {
        error?.let {
            snackbarHostState.showSnackbar(it, duration = SnackbarDuration.Long)
            viewModel.resetMessages()
        }
        successMessage?.let {
            snackbarHostState.showSnackbar(it, duration = SnackbarDuration.Short)
            viewModel.resetMessages()
        }
    }

    Scaffold(
        containerColor = CremaPastel,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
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
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Assignment,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Gestión de Pedidos",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${pedidos.size} pedidos totales",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = CafePastel)
                    }
                }
                pedidos.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No hay pedidos",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Chocolate.copy(alpha = 0.6f)
                        )
                    }
                }
                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(pedidos) { pedido ->
                            PedidoGestionCard(
                                pedido = pedido,
                                onCambiarEstado = {
                                    pedidoSeleccionado = pedido
                                    mostrarDialogoEstado = true
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // Diálogo para cambiar estado
    if (mostrarDialogoEstado && pedidoSeleccionado != null) {
        CambiarEstadoDialog(
            pedido = pedidoSeleccionado!!,
            onDismiss = { mostrarDialogoEstado = false },
            onConfirmar = { nuevoEstado ->
                viewModel.cambiarEstadoPedido(pedidoSeleccionado!!.id, nuevoEstado)
                mostrarDialogoEstado = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidoGestionCard(
    pedido: PedidoData,
    onCambiarEstado: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Pedido #${pedido.numeroPedido}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Chocolate
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Total: $${pedido.total}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = CafePastel,
                        fontWeight = FontWeight.Bold
                    )
                }

                EstadoChipDetallado(estado = pedido.estado)
            }

            pedido.fechaEntrega?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = Chocolate.copy(alpha = 0.6f),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Entrega: ${it.take(10)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Chocolate.copy(alpha = 0.6f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Botón para cambiar estado
            Button(
                onClick = onCambiarEstado,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = RosaSuave),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = null,
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Cambiar Estado", color = Color.White)
            }
        }
    }
}

@Composable
fun EstadoChipDetallado(estado: String) {
    val (backgroundColor, icon) = when (estado.uppercase()) {
        "PENDIENTE", "RECIBIDO" -> Color(0xFFFFA726) to Icons.Default.HourglassEmpty
        "EN_PREPARACION" -> Color(0xFF42A5F5) to Icons.Default.RestaurantMenu
        "LISTO" -> Color(0xFF66BB6A) to Icons.Default.CheckCircle
        "ENTREGADO" -> Color(0xFF4CAF50) to Icons.Default.Done
        "CANCELADO" -> Color(0xFFEF5350) to Icons.Default.Cancel
        else -> Color.Gray to Icons.Default.Info
    }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = estado.replace("_", " "),
                color = Color.White,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CambiarEstadoDialog(
    pedido: PedidoData,
    onDismiss: () -> Unit,
    onConfirmar: (String) -> Unit
) {
    val estados = listOf(
        "RECIBIDO" to "📋 Recibido",
        "EN_PREPARACION" to "👨‍🍳 En Preparación",
        "LISTO" to "✅ Listo",
        "ENTREGADO" to "🚚 Entregado",
        "CANCELADO" to "❌ Cancelado"
    )

    var estadoSeleccionado by remember { mutableStateOf(pedido.estado) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Cambiar Estado del Pedido",
                color = Chocolate,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                Text(
                    text = "Pedido: #${pedido.numeroPedido}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Chocolate.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(16.dp))

                estados.forEach { (estado, nombre) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = estadoSeleccionado == estado,
                            onClick = { estadoSeleccionado = estado },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = CafePastel
                            )
                        )
                        Text(
                            text = nombre,
                            modifier = Modifier.padding(start = 8.dp),
                            color = Chocolate
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirmar(estadoSeleccionado) },
                colors = ButtonDefaults.buttonColors(containerColor = CafePastel)
            ) {
                Text("Confirmar", color = Color.White)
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
