package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Note
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.ui.components.ValidatedPhoneField
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.CremaPastel
import com.example.panaderia.ui.theme.RosaSuave
import com.example.panaderia.utils.ValidationUtils
import com.example.panaderia.viewmodel.CarritoViewModel
import com.example.panaderia.viewmodel.CheckoutViewModel

@Composable
fun CheckoutScreen(
    carritoViewModel: CarritoViewModel = viewModel(),
    checkoutViewModel: CheckoutViewModel = viewModel(),
    onNavigateToHome: () -> Unit = {}
) {
    val items by carritoViewModel.items.collectAsState()
    val total by carritoViewModel.total.collectAsState()
    val isProcessing by checkoutViewModel.isProcessing.collectAsState()
    val orderSuccess by checkoutViewModel.orderSuccess.collectAsState()
    val error by checkoutViewModel.error.collectAsState()

    var direccion by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var notas by remember { mutableStateOf("") }
    var attemptedCheckout by remember { mutableStateOf(false) }

    // Validaciones
    val direccionValida = ValidationUtils.isNotEmpty(direccion)
    val telefonoValido = telefono.isEmpty() || ValidationUtils.isValidPhone(telefono)
    val canCheckout = direccionValida && telefonoValido

    LaunchedEffect(orderSuccess) {
        if (orderSuccess) {
            carritoViewModel.vaciarCarrito()
            kotlinx.coroutines.delay(2000)
            onNavigateToHome()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Finalizar Compra",
            style = MaterialTheme.typography.headlineMedium,
            color = Chocolate,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (orderSuccess) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFD4EDDA)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Éxito",
                        tint = Color(0xFF28A745),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "¡Pedido realizado con éxito!",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Chocolate
                    )
                    Text(
                        text = "Recibirás un correo de confirmación",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Chocolate.copy(alpha = 0.7f)
                    )
                }
            }
            return@Column
        }

        // Resumen de productos
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Resumen del Pedido",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(8.dp))
                items.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${item.producto.nombre} x${item.cantidad}",
                            color = Chocolate
                        )
                        Text(
                            text = "$${(item.producto.precio ?: 0.0) * item.cantidad}",
                            fontWeight = FontWeight.Bold,
                            color = Chocolate
                        )
                    }
                }
                Divider(modifier = Modifier.padding(vertical = 8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Total:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Chocolate
                    )
                    Text(
                        text = "$$total",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = RosaSuave
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Datos de envío
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Datos de Entrega",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Dirección con validación
                OutlinedTextField(
                    value = direccion,
                    onValueChange = { direccion = it },
                    label = { Text("Dirección de Entrega *") },
                    leadingIcon = {
                        Icon(Icons.Default.Home, contentDescription = null, tint = Chocolate)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    isError = attemptedCheckout && !direccionValida,
                    supportingText = if (attemptedCheckout && !direccionValida) {
                        { Text("La dirección es requerida", color = MaterialTheme.colorScheme.error) }
                    } else null,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate,
                        cursorColor = Chocolate
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Teléfono con validación
                ValidatedPhoneField(
                    value = telefono,
                    onValueChange = { telefono = it },
                    label = "Teléfono de Contacto",
                    showError = attemptedCheckout
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Notas adicionales
                OutlinedTextField(
                    value = notas,
                    onValueChange = { notas = it },
                    label = { Text("Notas Adicionales (opcional)") },
                    leadingIcon = {
                        Icon(Icons.Default.Note, contentDescription = null, tint = Chocolate)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    maxLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate,
                        cursorColor = Chocolate
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Error message
        error?.let {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF8D7DA))
            ) {
                Text(
                    text = it,
                    modifier = Modifier.padding(16.dp),
                    color = Color(0xFF721C24)
                )
            }
        }

        // Botón confirmar
        Button(
            onClick = {
                attemptedCheckout = true
                if (canCheckout) {
                    checkoutViewModel.crearPedido(items, direccion, telefono, notas, total)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Chocolate),
            shape = RoundedCornerShape(12.dp),
            enabled = !isProcessing && items.isNotEmpty()
        ) {
            if (isProcessing) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = Color.White
                )
            } else {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = null,
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Confirmar Pedido",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )
            }
        }
    }
}
