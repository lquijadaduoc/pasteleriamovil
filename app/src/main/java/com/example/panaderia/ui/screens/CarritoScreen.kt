package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.ui.theme.*
import com.example.panaderia.viewmodel.CarritoViewModel
import java.text.NumberFormat
import java.util.*

@Composable
fun CarritoScreen(
    carritoViewModel: CarritoViewModel = viewModel(),
    onNavigateToCheckout: () -> Unit = {}
) {
    val items by carritoViewModel.items.collectAsState()
    val total by carritoViewModel.total.collectAsState()
    val currencyFormat = remember { NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .padding(16.dp)
    ) {
        Text(
            text = "Mi Carrito",
            style = MaterialTheme.typography.headlineMedium,
            color = Chocolate,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (items.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "🛒",
                        style = MaterialTheme.typography.displayLarge
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Tu carrito está vacío",
                        style = MaterialTheme.typography.titleLarge,
                        color = MarronOscuro
                    )
                }
            }
            return@Column
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(items) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Emoji del producto
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .background(RosaSuave),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = item.producto.imagenUrl ?: "🍰",
                                style = MaterialTheme.typography.displayMedium
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        // Información del producto
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = item.producto.nombre ?: "Producto",
                                style = MaterialTheme.typography.titleMedium,
                                color = MarronOscuro,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = currencyFormat.format(item.producto.precio ?: 0.0),
                                style = MaterialTheme.typography.bodyLarge,
                                color = Chocolate
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            // Controles de cantidad
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {
                                        carritoViewModel.actualizarCantidad(item.producto.id, item.cantidad - 1)
                                    },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Remove,
                                        contentDescription = "Disminuir cantidad",
                                        tint = Chocolate
                                    )
                                }

                                Text(
                                    text = item.cantidad.toString(),
                                    style = MaterialTheme.typography.titleMedium,
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    fontWeight = FontWeight.Bold
                                )

                                IconButton(
                                    onClick = {
                                        carritoViewModel.actualizarCantidad(item.producto.id, item.cantidad + 1)
                                    },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Aumentar cantidad",
                                        tint = Chocolate
                                    )
                                }

                                Spacer(modifier = Modifier.weight(1f))

                                IconButton(
                                    onClick = {
                                        carritoViewModel.eliminarProducto(item.producto.id)
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Eliminar",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Resumen del carrito
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            colors = CardDefaults.cardColors(containerColor = RosaSuave)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Total:",
                        style = MaterialTheme.typography.titleLarge,
                        color = Chocolate,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = currencyFormat.format(total),
                        style = MaterialTheme.typography.titleLarge,
                        color = Chocolate,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { onNavigateToCheckout() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Chocolate
                    )
                ) {
                    Text(
                        text = "Proceder al pago",
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = { carritoViewModel.vaciarCarrito() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Vaciar carrito",
                        color = Chocolate
                    )
                }
            }
        }
    }
}
