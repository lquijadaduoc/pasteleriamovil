package com.example.panaderia.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.CremaPastel
import com.example.panaderia.ui.theme.GrisClaro
import com.example.panaderia.ui.theme.RosaSuave

@Composable
fun PanaderiaFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Chocolate)
            .padding(24.dp)
    ) {
        // Información de contacto
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = "Ubicación",
                    tint = CremaPastel,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Av. Los Carrera 500\nQuilpué, Chile",
                    style = MaterialTheme.typography.bodySmall,
                    color = CremaPastel,
                    textAlign = TextAlign.Center
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Teléfono",
                    tint = CremaPastel,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "+56 2 2234 5678",
                    style = MaterialTheme.typography.bodySmall,
                    color = CremaPastel,
                    textAlign = TextAlign.Center
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email",
                    tint = CremaPastel,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "team13@gruporeact.duocuc.cl",
                    style = MaterialTheme.typography.bodySmall,
                    color = CremaPastel,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Divider(color = RosaSuave, thickness = 1.dp)

        Spacer(modifier = Modifier.height(16.dp))

        // Mensaje institucional
        Text(
            text = "Desde 1975, endulzando los momentos más especiales de las familias chilenas",
            style = MaterialTheme.typography.bodyMedium,
            color = CremaPastel,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Copyright
        Text(
            text = "© 2025 Pastelería 1000 Sabores - Todos los derechos reservados",
            style = MaterialTheme.typography.bodySmall,
            color = GrisClaro,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

