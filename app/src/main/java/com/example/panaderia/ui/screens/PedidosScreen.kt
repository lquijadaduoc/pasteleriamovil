package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.data.model.PedidoData
import com.example.panaderia.ui.components.ProductIcon
import com.example.panaderia.ui.theme.*
import com.example.panaderia.viewmodel.PedidosViewModel
import java.text.NumberFormat
import java.util.*

@Composable
fun PedidosScreen(
    viewModel: PedidosViewModel = viewModel()
) {
    val pedidos by viewModel.pedidos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarPedidos()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .padding(16.dp)
    ) {
        // Header
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = RosaSuave),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingBag,
                    contentDescription = null,
                    tint = Chocolate,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Mis Pedidos",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Chocolate,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${pedidos.size} pedidos realizados",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MarronOscuro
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
                    CircularProgressIndicator(color = Chocolate)
                }
            }
            error != null -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Text(
                        text = error ?: "Error desconocido",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
            pedidos.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "📦",
                            style = MaterialTheme.typography.displayLarge
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No tienes pedidos aún",
                            style = MaterialTheme.typography.titleLarge,
                            color = MarronOscuro
                        )
                    }
                }
            }
            else -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(pedidos) { pedido ->
                        PedidoExpandableCard(pedido = pedido)
                    }
                }
            }
        }
    }
}

@Composable
private fun PedidoExpandableCard(pedido: PedidoData) {
    var expanded by remember { mutableStateOf(false) }
    val formatoPrecio = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header del pedido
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
                        text = "Total: ${formatoPrecio.format(pedido.total)}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = RosaSuave,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Estado del pedido
                PedidoEstadoChip(estado = pedido.estado)
            }

            // Fecha
            pedido.fechaCreacion?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Fecha: ${it.take(10)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = GrisClaro
                )
            }

            // Botón expandir/colapsar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (expanded) "Ocultar productos" else "Ver productos (${pedido.items?.size ?: 0})",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Chocolate
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Colapsar" else "Expandir",
                    tint = Chocolate
                )
            }

            // Productos expandidos
            if (expanded && !pedido.items.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = GrisClaro.copy(alpha = 0.3f))
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Productos del Pedido:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate
                )

                Spacer(modifier = Modifier.height(8.dp))

                pedido.items.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Icono del producto
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .background(
                                    color = RosaSuave,
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = com.example.panaderia.utils.ProductIconHelper.getIconForProduct(
                                    item.productoNombre ?: "Producto"
                                ),
                                fontSize = MaterialTheme.typography.headlineMedium.fontSize
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Información del producto
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${item.productoNombre ?: "Producto"} x${item.cantidad}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = Chocolate
                            )
                            Text(
                                text = formatoPrecio.format(item.precioUnitario),
                                style = MaterialTheme.typography.bodySmall,
                                color = GrisClaro
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PedidoEstadoChip(estado: String) {
    val (backgroundColor, textColor) = when (estado.uppercase()) {
        "PENDIENTE", "RECIBIDO" -> Color(0xFFFFF3CD) to Color(0xFF856404)
        "EN_PREPARACION" -> Color(0xFFD1ECF1) to Color(0xFF0C5460)
        "LISTO" -> Color(0xFFD4EDDA) to Color(0xFF155724)
        "ENTREGADO" -> Color(0xFFC3E6CB) to Color(0xFF155724)
        "CANCELADO" -> Color(0xFFF8D7DA) to Color(0xFF721C24)
        else -> Color.LightGray to Color.DarkGray
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = backgroundColor
    ) {
        Text(
            text = estado.replace("_", " "),
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}
