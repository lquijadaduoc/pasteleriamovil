package com.example.panaderia.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.panaderia.data.model.Producto
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.RosaSuave
import java.text.NumberFormat
import java.util.*

@Composable
fun ProductoCarousel(
    productos: List<Producto>,
    modifier: Modifier = Modifier,
    onProductoClick: (Producto) -> Unit = {}
) {
    Column(modifier = modifier) {
        Text(
            text = "Nuestros Productos Destacados",
            style = MaterialTheme.typography.headlineSmall,
            color = Chocolate,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(productos) { producto ->
                ProductoCard(
                    producto = producto,
                    onClick = { onProductoClick(producto) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductoCard(
    producto: Producto,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .width(200.dp)
            .height(280.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Emoji como imagen del producto
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(
                        color = RosaSuave,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = producto.imagenUrl?.takeIf { it.isNotBlank() } ?: "🎂",
                    style = MaterialTheme.typography.displayLarge
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Nombre del producto
            Text(
                text = producto.nombre?.takeIf { it.isNotBlank() } ?: "Producto sin nombre",
                style = MaterialTheme.typography.titleMedium,
                color = Chocolate,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Descripción
            Text(
                text = producto.descripcion?.takeIf { it.isNotBlank() } ?: "Delicioso producto de nuestra panadería",
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Precio
            val formatoPrecio = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
            val precio = producto.precio ?: 0.0
            Text(
                text = formatoPrecio.format(precio),
                style = MaterialTheme.typography.titleLarge,
                color = Chocolate,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
