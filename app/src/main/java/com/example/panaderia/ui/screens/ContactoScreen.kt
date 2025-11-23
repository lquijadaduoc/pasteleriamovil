package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.panaderia.ui.theme.*

@Composable
fun ContactoScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Header
        Text(
            text = "Contáctanos",
            style = MaterialTheme.typography.displaySmall,
            color = Chocolate,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Estamos aquí para ayudarte",
            style = MaterialTheme.typography.bodyLarge,
            color = MarronOscuro,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Información de contacto
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = RosaSuave
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                ContactInfoRow(
                    icon = Icons.Default.Place,
                    title = "Dirección",
                    info = "Av. Los Carrera 500\nQuilpué, Chile"
                )
                Spacer(modifier = Modifier.height(16.dp))
                ContactInfoRow(
                    icon = Icons.Default.Phone,
                    title = "Teléfono",
                    info = "+56 2 2234 5678"
                )
                Spacer(modifier = Modifier.height(16.dp))
                ContactInfoRow(
                    icon = Icons.Default.Email,
                    title = "Email",
                    info = "team13@gruporeact.duocuc.cl"
                )
                Spacer(modifier = Modifier.height(16.dp))
                ContactInfoRow(
                    icon = Icons.Default.DateRange,
                    title = "Horarios de Atención",
                    info = "Lunes a Viernes: 8:00 - 20:00\nSábados: 8:00 - 18:00\nDomingos: 9:00 - 15:00"
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Redes sociales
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
                    text = "Síguenos en Redes Sociales",
                    style = MaterialTheme.typography.titleLarge,
                    color = Chocolate,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    SocialMediaButton(
                        icon = Icons.Default.Share,
                        label = "Facebook",
                        onClick = { /* TODO: Open Facebook */ }
                    )
                    SocialMediaButton(
                        icon = Icons.Default.PhotoCamera,
                        label = "Instagram",
                        onClick = { /* TODO: Open Instagram */ }
                    )
                    SocialMediaButton(
                        icon = Icons.Default.Phone,
                        label = "WhatsApp",
                        onClick = { /* TODO: Open WhatsApp */ }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SocialMediaButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(56.dp)
                .background(RosaSuave, RoundedCornerShape(12.dp))
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Chocolate,
                modifier = Modifier.size(32.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = Chocolate
        )
    }
}

@Composable
fun ContactInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    info: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = Chocolate,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = GrisClaro
            )
            Text(
                text = info,
                style = MaterialTheme.typography.bodyLarge,
                color = Chocolate
            )
        }
    }
}
