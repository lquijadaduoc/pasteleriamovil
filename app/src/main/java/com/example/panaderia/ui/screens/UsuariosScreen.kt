package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.panaderia.ui.theme.*

@Composable
fun UsuariosScreen(
    usuarios: List<String> = listOf(),
    onDelete: (String) -> Unit = {},
    onEdit: (String) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .padding(16.dp)
    ) {
        Text(text = "Usuarios", style = MaterialTheme.typography.headlineMedium, color = Chocolate)
        Spacer(modifier = Modifier.height(8.dp))

        if (usuarios.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text(text = "No hay usuarios", color = MarronOscuro)
            }
            return@Column
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(usuarios.filter { it.isNotBlank() }) { usuario ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = usuario, style = MaterialTheme.typography.bodyLarge, color = MarronOscuro)
                    }
                }
            }
        }
    }
}
