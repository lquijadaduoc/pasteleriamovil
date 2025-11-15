package com.example.panaderia.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.model.TipoProducto
import com.example.panaderia.ui.theme.RosaSuave

/**
 * Componente reutilizable para mostrar iconos de productos
 */
@Composable
fun ProductIcon(
    producto: Producto,
    modifier: Modifier = Modifier,
    size: Dp = 100.dp,
    backgroundColor: androidx.compose.ui.graphics.Color = RosaSuave
) {
    Box(
        modifier = modifier
            .size(size)
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = getIconoProducto(producto),
            style = when {
                size <= 50.dp -> MaterialTheme.typography.headlineMedium
                size <= 80.dp -> MaterialTheme.typography.displaySmall
                else -> MaterialTheme.typography.displayLarge
            }
        )
    }
}

/**
 * Obtiene el emoji apropiado para el producto basándose en su tipo, categoría o imagen
 */
fun getIconoProducto(producto: Producto): String {
    // 1. Si tiene imagenUrl o imagen y es un emoji, usarlo
    val imagenUrl = producto.imagenUrl ?: producto.imagen
    if (!imagenUrl.isNullOrBlank() && imagenUrl.length <= 4) {
        return imagenUrl
    }

    // 2. Basarse en el tipo de producto
    val tipo = producto.tipo ?: producto.tipoProducto
    tipo?.let {
        when (it) {
            TipoProducto.TORTA -> {
                // Determinar por categoría o forma si es posible
                return when {
                    producto.categoria?.contains("CIRCULAR", ignoreCase = true) == true -> "🎂"
                    producto.categoria?.contains("CUADRADA", ignoreCase = true) == true -> "🍰"
                    producto.nombre.contains("chocolate", ignoreCase = true) -> "🎂"
                    producto.nombre.contains("red velvet", ignoreCase = true) -> "❤️"
                    else -> "🎂"
                }
            }
            TipoProducto.PASTEL -> "🍰"
            TipoProducto.GALLETA -> {
                return when {
                    producto.nombre.contains("chips", ignoreCase = true) -> "🍪"
                    producto.nombre.contains("jengibre", ignoreCase = true) -> "🎄"
                    else -> "🍪"
                }
            }
            TipoProducto.POSTRE -> {
                return when {
                    producto.categoria?.contains("CUPCAKE", ignoreCase = true) == true -> "🧁"
                    producto.nombre.contains("cupcake", ignoreCase = true) -> "🧁"
                    producto.nombre.contains("donut", ignoreCase = true) -> "🍩"
                    producto.nombre.contains("macarron", ignoreCase = true) -> "🥐"
                    producto.nombre.contains("brownie", ignoreCase = true) -> "🍫"
                    producto.nombre.contains("cheesecake", ignoreCase = true) -> "🧀"
                    else -> "🧁"
                }
            }
        }
    }

    // 3. Basarse en la categoría
    producto.categoria?.let { categoria ->
        return when {
            categoria.contains("CUPCAKE", ignoreCase = true) -> "🧁"
            categoria.contains("GALLETA", ignoreCase = true) -> "🍪"
            categoria.contains("TORTA", ignoreCase = true) -> "🎂"
            categoria.contains("PASTEL", ignoreCase = true) -> "🍰"
            else -> "🎂"
        }
    }

    // 4. Basarse en el nombre del producto
    return when {
        producto.nombre.contains("cupcake", ignoreCase = true) -> "🧁"
        producto.nombre.contains("galleta", ignoreCase = true) -> "🍪"
        producto.nombre.contains("donut", ignoreCase = true) -> "🍩"
        producto.nombre.contains("pastel", ignoreCase = true) -> "🍰"
        producto.nombre.contains("brownie", ignoreCase = true) -> "🍫"
        else -> "🎂" // Por defecto
    }
}
