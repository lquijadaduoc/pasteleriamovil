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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.ui.theme.CafePastel
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.CremaPastel
import com.example.panaderia.ui.theme.RosaSuave
import com.example.panaderia.viewmodel.UsuariosViewModel

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val email: String = "",
    val role: String = "user",
    val telefono: String = ""
)

@OptIn(ExperimentalMaterialApi::class, ExperimentalMaterial3Api::class)
@Composable
fun MantenedorUsuariosScreen(
    viewModel: UsuariosViewModel = viewModel()
) {
    val usuarios by viewModel.usuarios.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    var showEditDialog by remember { mutableStateOf(false) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var usuarioToEdit by remember { mutableStateOf<Usuario?>(null) }

    LaunchedEffect(Unit) {
        viewModel.cargarUsuarios()
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showCreateDialog = true },
                containerColor = CafePastel,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Usuario")
            }
        },
        containerColor = CremaPastel
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Mantenedor de Usuarios",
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
                        CircularProgressIndicator(color = CafePastel)
                    }
                }
                error != null -> {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8D7DA))
                    ) {
                        Text(
                            text = "Error: $error",
                            color = Color(0xFF721C24),
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
                usuarios.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                modifier = Modifier.size(64.dp),
                                tint = Chocolate.copy(alpha = 0.3f)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "No hay usuarios registrados",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Chocolate.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
                else -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(items = usuarios, key = { it.id }) { usuario ->
                            val dismissState = rememberDismissState(
                                confirmStateChange = {
                                    when (it) {
                                        DismissValue.DismissedToEnd -> {
                                            usuarioToEdit = usuario
                                            showEditDialog = true
                                            false
                                        }
                                        DismissValue.DismissedToStart -> {
                                            viewModel.eliminarUsuario(usuario.id)
                                            true
                                        }
                                        else -> false
                                    }
                                }
                            )

                            SwipeToDismiss(
                                state = dismissState,
                                directions = setOf(DismissDirection.StartToEnd, DismissDirection.EndToStart),
                                background = {
                                    val direction = dismissState.dismissDirection ?: return@SwipeToDismiss
                                    val color by animateColorAsState(
                                        when (dismissState.targetValue) {
                                            DismissValue.Default -> CremaPastel
                                            DismissValue.DismissedToEnd -> Color(0xFF4CAF50)
                                            DismissValue.DismissedToStart -> Color(0xFFFF6B6B)
                                        },
                                        label = "color"
                                    )
                                    val alignment = when (direction) {
                                        DismissDirection.StartToEnd -> Alignment.CenterStart
                                        DismissDirection.EndToStart -> Alignment.CenterEnd
                                    }
                                    val icon = when (direction) {
                                        DismissDirection.StartToEnd -> Icons.Default.Edit
                                        DismissDirection.EndToStart -> Icons.Default.Delete
                                    }
                                    val text = when (direction) {
                                        DismissDirection.StartToEnd -> "Editar"
                                        DismissDirection.EndToStart -> "Eliminar"
                                    }

                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(color, RoundedCornerShape(12.dp))
                                            .padding(horizontal = 20.dp),
                                        contentAlignment = alignment
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(imageVector = icon, contentDescription = text, tint = Color.White)
                                            Text(text = text, color = Color.White, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                },
                                dismissContent = {
                                    UsuarioCard(usuario)
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showEditDialog && usuarioToEdit != null) {
        UsuarioEditDialog(
            usuario = usuarioToEdit!!,
            onDismiss = { showEditDialog = false },
            onConfirm = { editado ->
                viewModel.actualizarUsuario(editado)
                showEditDialog = false
            }
        )
    }

    if (showCreateDialog) {
        UsuarioCreateDialog(
            onDismiss = { showCreateDialog = false },
            onConfirm = { nuevo ->
                viewModel.crearUsuario(nuevo)
                showCreateDialog = false
            }
        )
    }
}

@Composable
fun UsuarioCard(usuario: Usuario) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier.size(60.dp),
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = CremaPastel)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Chocolate,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = usuario.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = usuario.email,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Chocolate.copy(alpha = 0.7f)
                )
                if (usuario.telefono.isNotBlank()) {
                    Text(
                        text = "Tel: ${usuario.telefono}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Chocolate.copy(alpha = 0.6f)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (usuario.role == "admin") CafePastel else Color(0xFF4CAF50)
                    ),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = if (usuario.role == "admin") "Administrador" else "Usuario",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun UsuarioEditDialog(
    usuario: Usuario,
    onDismiss: () -> Unit,
    onConfirm: (Usuario) -> Unit
) {
    var nombre by remember { mutableStateOf(usuario.nombre) }
    var email by remember { mutableStateOf(usuario.email) }
    var telefono by remember { mutableStateOf(usuario.telefono) }
    var role by remember { mutableStateOf(usuario.role) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar Usuario", color = Chocolate, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CafePastel,
                        focusedLabelColor = CafePastel
                    )
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CafePastel,
                        focusedLabelColor = CafePastel
                    )
                )
                OutlinedTextField(
                    value = telefono,
                    onValueChange = { telefono = it },
                    label = { Text("Teléfono") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CafePastel,
                        focusedLabelColor = CafePastel
                    )
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(usuario.copy(nombre = nombre, email = email, telefono = telefono, role = role)) },
                colors = ButtonDefaults.buttonColors(containerColor = CafePastel)
            ) {
                Text("Guardar", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = Chocolate)
            }
        },
        containerColor = CremaPastel
    )
}

@Composable
fun UsuarioCreateDialog(
    onDismiss: () -> Unit,
    onConfirm: (Usuario) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Crear Usuario", color = Chocolate, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CafePastel,
                        focusedLabelColor = CafePastel
                    )
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CafePastel,
                        focusedLabelColor = CafePastel
                    )
                )
                OutlinedTextField(
                    value = telefono,
                    onValueChange = { telefono = it },
                    label = { Text("Teléfono") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CafePastel,
                        focusedLabelColor = CafePastel
                    )
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (nombre.isNotBlank() && email.isNotBlank()) {
                        onConfirm(Usuario(nombre = nombre, email = email, telefono = telefono))
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = CafePastel)
            ) {
                Text("Crear", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = Chocolate)
            }
        },
        containerColor = CremaPastel
    )
}

