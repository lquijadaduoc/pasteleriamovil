package com.example.panaderia.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.panaderia.utils.VibrationHelper

/**
 * EJEMPLO DE USO DE VIBRACIÓN
 *
 * Este es un ejemplo de cómo implementar vibración en cualquier pantalla.
 * Copia estos ejemplos en tus botones para agregar feedback táctil.
 */

@Composable
fun EjemploVibracionScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // EJEMPLO 1: Vibración al hacer click en botón normal
        Button(
            onClick = {
                VibrationHelper.vibrarClick(context)
                // ... tu lógica aquí
            }
        ) {
            Text("Click con vibración")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // EJEMPLO 2: Vibración de éxito al agregar al carrito
        Button(
            onClick = {
                // Agregar producto al carrito
                VibrationHelper.vibrarExito(context)
            }
        ) {
            Text("Agregar al carrito ✅")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // EJEMPLO 3: Vibración de error
        Button(
            onClick = {
                // Si hay un error
                VibrationHelper.vibrarError(context)
            }
        ) {
            Text("Error ❌")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // EJEMPLO 4: Vibración de confirmación
        Button(
            onClick = {
                // Al confirmar pedido
                VibrationHelper.vibrarConfirmacion(context)
            }
        ) {
            Text("Confirmar pedido")
        }
    }
}

// EJEMPLO DE INTEGRACIÓN EN TUS SCREENS EXISTENTES:

/*
// En CarritoScreen.kt, botón "Agregar al carrito":
Button(
    onClick = {
        VibrationHelper.vibrarClick(context)
        carritoViewModel.agregarProducto(producto)
    }
) {
    Text("Agregar al carrito")
}

// En CheckoutScreen.kt, botón "Confirmar pedido":
Button(
    onClick = {
        VibrationHelper.vibrarConfirmacion(context)
        checkoutViewModel.confirmarPedido()
    }
) {
    Text("Confirmar pedido")
}

// Cuando se completa un pedido exitosamente:
LaunchedEffect(pedidoExitoso) {
    if (pedidoExitoso) {
        VibrationHelper.vibrarExito(context)
        // Navegar a pantalla de éxito
    }
}

// Cuando hay un error:
LaunchedEffect(error) {
    if (error != null) {
        VibrationHelper.vibrarError(context)
        // Mostrar mensaje de error
    }
}
*/

