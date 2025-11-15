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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.data.model.PedidoData
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.CremaPastel
import com.example.panaderia.ui.theme.RosaSuave
import com.example.panaderia.viewmodel.PedidosViewModel

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun MisPedidosScreen(
    viewModel: PedidosViewModel = viewModel()
) {
    val pedidos by viewModel.pedidos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    var showEditDialog by remember { mutableStateOf(false) }
    var pedidoToEdit by remember { mutableStateOf<PedidoData?>(null) }

    LaunchedEffect(Unit) {
        viewModel.cargarPedidos()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .padding(16.dp)
    ) {
        Text(
            text = "Mis Pedidos",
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
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Error: $error",
                            color = Chocolate
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextButton(onClick = { viewModel.cargarPedidos() }) {
                            Text("Reintentar")
                        }
                    }
                }
            }
            pedidos.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No tienes pedidos",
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
                        PedidoCard(pedido = pedido)
                    }
                }
            }
        }
    }

    // Diálogo de edición
    if (showEditDialog && pedidoToEdit != null) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = {
                Text(
                    text = "Editar Pedido #${pedidoToEdit?.numeroPedido}",
                    color = Chocolate
                )
            },
            text = {
                Text(
                    text = "Esta función permitirá editar los detalles del pedido. Por ahora, contacta con el administrador.",
                    color = Chocolate
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { showEditDialog = false }
                ) {
                    Text("Aceptar", color = RosaSuave)
                }
            },
            containerColor = CremaPastel
        )
    }
}

@Composable
fun PedidoCard(pedido: PedidoData) {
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
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Pedido #${pedido.numeroPedido}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate
                )
                EstadoChip(estado = pedido.estado)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Subtotal: $${pedido.subtotal}",
                style = MaterialTheme.typography.bodyMedium,
                color = Chocolate.copy(alpha = 0.7f)
            )

            if (pedido.descuento > 0) {
                Text(
                    text = "Descuento: -$${pedido.descuento}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF4CAF50)
                )
            }

            Text(
                text = "Total: $${pedido.total}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Chocolate
            )

            pedido.fechaEntrega?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Fecha de entrega: ${it.take(10)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Chocolate.copy(alpha = 0.6f)
                )
            }
        }
    }
}

@Composable
fun EstadoChip(estado: String) {
    val backgroundColor = when (estado.uppercase()) {
        "PENDIENTE", "RECIBIDO" -> Color(0xFFFFA726)
        "EN_PREPARACION" -> Color(0xFF42A5F5)
        "LISTO" -> Color(0xFF66BB6A)
        "ENTREGADO" -> Color(0xFF4CAF50)
        "CANCELADO" -> Color(0xFFEF5350)
        else -> Color.Gray
    }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = backgroundColor
    ) {
        Text(
            text = estado.replace("_", " "),
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            color = Color.White,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold
        )
    }
}
