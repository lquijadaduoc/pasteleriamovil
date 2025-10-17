package com.example.panaderia.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.panaderia.navigation.Screen
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.CremaPastel
import com.example.panaderia.ui.theme.RosaSuave

@Composable
fun NavigationDrawerContent(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    onCloseDrawer: () -> Unit
) {
    ModalDrawerSheet(
        drawerContainerColor = CremaPastel
    ) {
        // Header del drawer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(RosaSuave)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Pastelería",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Chocolate
                )
                Text(
                    text = "1000 Sabores",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Chocolate
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Items del menú
        DrawerMenuItem(
            icon = Icons.Default.Home,
            label = "Inicio",
            isSelected = currentRoute == Screen.Inicio.route,
            onClick = {
                onNavigate(Screen.Inicio.route)
                onCloseDrawer()
            }
        )

        DrawerMenuItem(
            icon = Icons.Default.ShoppingCart,
            label = "Catálogo",
            isSelected = currentRoute == Screen.Catalogo.route,
            onClick = {
                onNavigate(Screen.Catalogo.route)
                onCloseDrawer()
            }
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        DrawerMenuItem(
            icon = Icons.Default.Person,
            label = "Registrarse",
            isSelected = currentRoute == Screen.Registro.route,
            onClick = {
                onNavigate(Screen.Registro.route)
                onCloseDrawer()
            }
        )

        DrawerMenuItem(
            icon = Icons.Default.AccountCircle,
            label = "Iniciar Sesión",
            isSelected = currentRoute == Screen.Login.route,
            onClick = {
                onNavigate(Screen.Login.route)
                onCloseDrawer()
            }
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        DrawerMenuItem(
            icon = Icons.Default.Email,
            label = "Contacto",
            isSelected = currentRoute == Screen.Contacto.route,
            onClick = {
                onNavigate(Screen.Contacto.route)
                onCloseDrawer()
            }
        )
    }
}

@Composable
fun DrawerMenuItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) RosaSuave else CremaPastel
    val contentColor = if (isSelected) Chocolate else Chocolate.copy(alpha = 0.7f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = contentColor
        )
    }
}
