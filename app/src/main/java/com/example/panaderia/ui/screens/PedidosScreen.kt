package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.panaderia.ui.theme.*

@Composable
fun PedidosScreen(
    pedidos: List<String> = listOf()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .padding(16.dp)
    ) {
        Text(text = "Mis Pedidos", style = MaterialTheme.typography.headlineMedium, color = Chocolate)
        Spacer(modifier = Modifier.height(8.dp))

        if (pedidos.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "No tienes pedidos aún", color = MarronOscuro)
            }
            return@Column
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(pedidos.filter { it.isNotBlank() }) { pedido ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = pedido, style = MaterialTheme.typography.titleMedium, color = MarronOscuro)
                        // Aquí podrías agregar más detalles del pedido
                    }
                }
            }
        }
    }
}
