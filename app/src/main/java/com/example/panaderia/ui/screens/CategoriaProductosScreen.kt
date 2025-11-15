package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.data.model.Producto
import com.example.panaderia.ui.components.ProductIcon
import com.example.panaderia.ui.theme.*
import com.example.panaderia.viewmodel.CategoriaProductosViewModel
import java.text.NumberFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriaProductosScreen(
    categoriaId: String,
    viewModel: CategoriaProductosViewModel = viewModel(),
    onProductoClick: (String) -> Unit,
    onNavigateBack: () -> Unit = {}
) {
    val categoria by viewModel.categoria.collectAsState()
    val productos by viewModel.productos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(categoriaId) {
        viewModel.cargarProductosPorCategoria(categoriaId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = categoria?.nombre ?: "Productos",
                        color = Chocolate
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = Chocolate
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CremaPastel
                )
            )
        },
        containerColor = CremaPastel
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Chocolate)
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    // Header de la categoría
                    categoria?.let { cat ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 24.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = RosaSuave
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = cat.icono,
                                    style = MaterialTheme.typography.displayLarge
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = cat.nombre,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Chocolate,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = cat.descripcion,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MarronOscuro,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    Text(
                        text = "Productos disponibles (${productos.size})",
                        style = MaterialTheme.typography.titleLarge,
                        color = Chocolate,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Grid de productos
                    if (productos.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No hay productos en esta categoría",
                                style = MaterialTheme.typography.bodyLarge,
                                color = GrisClaro
                            )
                        }
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.height(600.dp)
                        ) {
                            items(productos) { producto ->
                                ProductoGridCard(
                                    producto = producto,
                                    onClick = { onProductoClick(producto.codigo ?: "") }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductoGridCard(
    producto: Producto,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Usar ProductIcon en lugar de emoji directo
            ProductIcon(
                producto = producto,
                size = 70.dp,
                backgroundColor = RosaSuave
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Código del producto
            Text(
                text = producto.codigo ?: "Sin código",
                style = MaterialTheme.typography.labelSmall,
                color = GrisClaro
            )

            // Nombre del producto
            Text(
                text = producto.nombre ?: "Sin nombre",
                style = MaterialTheme.typography.titleSmall,
                color = Chocolate,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )

            // Precio
            val formatoPrecio = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))
            Text(
                text = formatoPrecio.format(producto.precio ?: 0.0),
                style = MaterialTheme.typography.titleMedium,
                color = Chocolate,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
