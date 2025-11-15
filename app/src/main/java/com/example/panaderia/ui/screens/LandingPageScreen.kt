package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.ui.components.PanaderiaFooter
import com.example.panaderia.ui.components.ProductoCarousel
import com.example.panaderia.ui.theme.*
import com.example.panaderia.viewmodel.HomeViewModel

@Composable
fun LandingPageScreen(
    onNavigateToCatalogo: () -> Unit = {},
    onNavigateToProducto: (String) -> Unit = {},
    viewModel: HomeViewModel = viewModel()
) {
    val productosDestacados by viewModel.productosDestacados.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val useOfflineMode by viewModel.useOfflineMode.collectAsState()
    val apiHealthStatus by viewModel.apiHealthStatus.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .verticalScroll(rememberScrollState())
    ) {
        // Indicador de estado de la API
        if (useOfflineMode) {
            ApiStatusBanner(
                isOffline = true,
                message = error ?: "Modo offline",
                onRetry = { viewModel.reintentar() }
            )
        }

        // Hero Section
        HeroSection(onVerCatalogoClick = onNavigateToCatalogo)

        Spacer(modifier = Modifier.height(24.dp))

        // Carrusel de productos destacados
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Chocolate)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Verificando conexión...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MarronOscuro
                    )
                }
            }
        } else {
            ProductoCarousel(
                productos = productosDestacados,
                onProductoClick = { producto ->
                    producto.codigo?.let { codigo ->
                        onNavigateToProducto(codigo)
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Sección de historia
        HistoriaSection()

        Spacer(modifier = Modifier.height(32.dp))

        // Sección de promociones
        PromocionesSection()

        Spacer(modifier = Modifier.height(32.dp))

        // Sección de impacto comunitario
        ImpactoComunitarioSection()

        Spacer(modifier = Modifier.height(32.dp))

        // Footer
        PanaderiaFooter()
    }
}

@Composable
fun HeroSection(onVerCatalogoClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(RosaSuave)
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "50 Años",
                style = MaterialTheme.typography.displayLarge,
                color = Chocolate,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Endulzando Vidas",
                style = MaterialTheme.typography.displayMedium,
                color = Chocolate,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Desde 1975, creando momentos inolvidables con nuestras recetas tradicionales y el amor por la repostería",
                style = MaterialTheme.typography.bodyLarge,
                color = MarronOscuro,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onVerCatalogoClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Chocolate,
                    contentColor = CremaPastel
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .height(56.dp)
                    .widthIn(min = 200.dp)
            ) {
                Text(
                    text = "Ver Catálogo",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
fun HistoriaSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "Nuestra Historia",
            style = MaterialTheme.typography.headlineMedium,
            color = Chocolate,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🏆",
                        style = MaterialTheme.typography.displaySmall
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Récord Guinness 1995",
                            style = MaterialTheme.typography.titleLarge,
                            color = Chocolate
                        )
                        Text(
                            text = "La torta más grande del mundo",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisClaro
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "En 1995, nuestra pastelería participó en la creación de la torta más grande del mundo, un hito que nos consolidó como referentes en la repostería chilena. Este logro refleja nuestro compromiso con la excelencia y la innovación.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MarronOscuro
                )
            }
        }
    }
}

@Composable
fun PromocionesSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(DoradoSuave)
            .padding(24.dp)
    ) {
        Text(
            text = "Promociones Especiales",
            style = MaterialTheme.typography.headlineMedium,
            color = Chocolate,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Promoción adultos mayores
        PromoCard(
            emoji = "👴👵",
            titulo = "50% de Descuento",
            descripcion = "Para nuestros clientes mayores de 50 años. ¡Celebramos la experiencia y la sabiduría!",
            color = RosaSuave
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Promoción código especial
        PromoCard(
            emoji = "🎉",
            titulo = "Código FELICES50",
            descripcion = "10% de descuento de por vida al registrarte con este código especial de aniversario",
            color = CremaPastel
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Promoción estudiantes Duoc
        PromoCard(
            emoji = "🎓",
            titulo = "Torta Gratis",
            descripcion = "Estudiantes de Duoc UC: ¡Torta gratis en tu cumpleaños! Regístrate con tu correo institucional",
            color = RosaSuave
        )
    }
}

@Composable
fun PromoCard(
    emoji: String,
    titulo: String,
    descripcion: String,
    color: androidx.compose.ui.graphics.Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = color
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = emoji,
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.padding(end = 16.dp)
            )
            Column {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleLarge,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MarronOscuro
                )
            }
        }
    }
}

@Composable
fun ImpactoComunitarioSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "Impacto Comunitario",
            style = MaterialTheme.typography.headlineMedium,
            color = Chocolate,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "🤝 Apoyando a la Próxima Generación",
                    style = MaterialTheme.typography.titleLarge,
                    color = Chocolate
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Colaboramos estrechamente con estudiantes de gastronomía de Duoc UC, brindándoles oportunidades de aprendizaje práctico y desarrollo profesional. Cada compra que realizas contribuye a formar a los futuros maestros pasteleros de Chile.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MarronOscuro
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ImpactStat("150+", "Estudiantes\nFormados")
                    ImpactStat("50", "Años de\nTradición")
                    ImpactStat("1000+", "Recetas\nÚnicas")
                }
            }
        }
    }
}

@Composable
fun ImpactStat(numero: String, descripcion: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(8.dp)
    ) {
        Text(
            text = numero,
            style = MaterialTheme.typography.headlineMedium,
            color = Chocolate
        )
        Text(
            text = descripcion,
            style = MaterialTheme.typography.bodySmall,
            color = GrisClaro,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ApiStatusBanner(
    isOffline: Boolean,
    message: String,
    onRetry: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isOffline) RosaSuave else Color.Transparent
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = Chocolate,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            if (isOffline) {
                Button(
                    onClick = onRetry,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Chocolate,
                        contentColor = CremaPastel
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(40.dp)
                ) {
                    Text(
                        text = "Reintentar",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
