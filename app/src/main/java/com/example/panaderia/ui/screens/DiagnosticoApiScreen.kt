package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.network.ApiHealthChecker
import com.example.panaderia.network.ApiHealthStatus
import com.example.panaderia.ui.theme.*
import com.example.panaderia.viewmodel.HomeViewModel
import kotlinx.coroutines.launch

@Composable
fun DiagnosticoApiScreen(
    viewModel: HomeViewModel = viewModel()
) {
    var isTestingConnection by remember { mutableStateOf(false) }
    var connectionResult by remember { mutableStateOf<ApiHealthStatus?>(null) }
    var lastTestTime by remember { mutableStateOf<String?>(null) }

    val scope = rememberCoroutineScope()
    val apiHealthStatus by viewModel.apiHealthStatus.collectAsState()
    val useOfflineMode by viewModel.useOfflineMode.collectAsState()
    val productosDestacados by viewModel.productosDestacados.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Diagnóstico de Conexión API",
            style = MaterialTheme.typography.headlineMedium,
            color = Chocolate,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Estado actual de la API
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (useOfflineMode) RosaSuave else DoradoSuave
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = if (useOfflineMode) Icons.Default.Close else Icons.Default.Check,
                        contentDescription = null,
                        tint = if (useOfflineMode) Color.Red else Color.Green,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (useOfflineMode) "Modo Offline" else "Conectado a API",
                            style = MaterialTheme.typography.titleLarge,
                            color = Chocolate,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = apiHealthStatus?.getMessage() ?: "Estado desconocido",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MarronOscuro
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Información de la API
        InfoCard(
            titulo = "URL de la API",
            contenido = "http://168.197.50.14:8080/api/",
            icono = "🌐"
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            titulo = "Productos Cargados",
            contenido = "${productosDestacados.size} productos disponibles",
            icono = "📦"
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            titulo = "Fuente de Datos",
            contenido = if (useOfflineMode) "Datos locales de respaldo" else "API externa",
            icono = if (useOfflineMode) "💾" else "🌍"
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón de prueba manual
        Button(
            onClick = {
                scope.launch {
                    isTestingConnection = true
                    lastTestTime = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault())
                        .format(java.util.Date())

                    connectionResult = ApiHealthChecker.checkApiHealth()
                    isTestingConnection = false
                }
            },
            enabled = !isTestingConnection,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Chocolate,
                contentColor = CremaPastel
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            if (isTestingConnection) {
                CircularProgressIndicator(
                    color = CremaPastel,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Probando conexión...")
            } else {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Probar Conexión API")
            }
        }

        // Resultado de la prueba manual
        connectionResult?.let { result ->
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (result.isHealthy()) DoradoSuave else RosaSuave
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (result.isHealthy()) Icons.Default.Check else Icons.Default.Close,
                            contentDescription = null,
                            tint = if (result.isHealthy()) Color.Green else Color.Red
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Resultado de Prueba",
                            style = MaterialTheme.typography.titleMedium,
                            color = Chocolate,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = result.getMessage(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MarronOscuro
                    )

                    lastTestTime?.let { time ->
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Probado a las: $time",
                            style = MaterialTheme.typography.bodySmall,
                            color = GrisClaro
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botón para recargar datos
        OutlinedButton(
            onClick = { viewModel.reintentar() },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Chocolate
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Recargar Productos")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Información adicional
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "ℹ️ Información",
                    style = MaterialTheme.typography.titleMedium,
                    color = Chocolate,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "• La app funciona sin conexión a internet\n" +
                          "• Si la API externa no responde, se muestran productos de ejemplo\n" +
                          "• Firebase funciona independientemente de la API externa\n" +
                          "• Los datos se actualizan automáticamente cuando la API vuelve a estar disponible",
                    style = MaterialTheme.typography.bodySmall,
                    color = MarronOscuro
                )
            }
        }
    }
}

@Composable
private fun InfoCard(
    titulo: String,
    contenido: String,
    icono: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = icono,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(end = 16.dp)
            )
            Column {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleMedium,
                    color = Chocolate,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = contenido,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MarronOscuro
                )
            }
        }
    }
}
