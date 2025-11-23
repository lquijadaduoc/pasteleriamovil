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
import com.google.firebase.auth.FirebaseUser

@Composable
fun NavigationDrawerContent(
    currentRoute: String,
    user: FirebaseUser?,
    role: String?,
    userName: String?,
    cartItemCount: Int = 0,
    onNavigate: (String) -> Unit,
    onCloseDrawer: () -> Unit,
    onSignOut: () -> Unit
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
                Spacer(modifier = Modifier.height(8.dp))
                val displayUserName = (userName?.takeIf { it.isNotBlank() }
                    ?: user?.displayName?.takeIf { it.isNotBlank() }
                    ?: user?.email?.takeIf { it.isNotBlank() })
                if (!displayUserName.isNullOrBlank()) {
                    Text(
                        text = displayUserName,
                        style = MaterialTheme.typography.titleMedium,
                        color = Chocolate,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Items del menú principales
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

        if (user == null) {
            // Usuario NO autenticado - Opciones de login/registro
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
        } else {
            // Usuario autenticado - Mi Carrito con badge
            DrawerMenuItem(
                icon = Icons.Default.ShoppingCart,
                label = "Mi Carrito",
                isSelected = currentRoute == Screen.Carrito.route,
                badgeCount = cartItemCount,
                onClick = {
                    onNavigate(Screen.Carrito.route)
                    onCloseDrawer()
                }
            )

            DrawerMenuItem(
                icon = Icons.Default.List,
                label = "Mis Pedidos",
                isSelected = currentRoute == Screen.Pedidos.route,
                onClick = {
                    onNavigate(Screen.Pedidos.route)
                    onCloseDrawer()
                }
            )

            // Opciones de administrador
            if (role == "admin") {
                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Text(
                    text = "ADMINISTRACIÓN",
                    style = MaterialTheme.typography.labelSmall,
                    color = Chocolate.copy(alpha = 0.6f),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )

                DrawerMenuItem(
                    icon = Icons.Default.Build,
                    label = "Mantenedor de Productos",
                    isSelected = currentRoute == Screen.MantenedorProductos.route,
                    onClick = {
                        onNavigate(Screen.MantenedorProductos.route)
                        onCloseDrawer()
                    }
                )

                DrawerMenuItem(
                    icon = Icons.Default.Analytics,
                    label = "Dashboard de Ventas",
                    isSelected = currentRoute == Screen.Dashboard.route,
                    onClick = {
                        onNavigate(Screen.Dashboard.route)
                        onCloseDrawer()
                    }
                )

                DrawerMenuItem(
                    icon = Icons.Default.Person,
                    label = "Mantenedor de Usuarios",
                    isSelected = currentRoute == Screen.Usuarios.route,
                    onClick = {
                        onNavigate(Screen.Usuarios.route)
                        onCloseDrawer()
                    }
                )

                DrawerMenuItem(
                    icon = Icons.Default.ShoppingBag,
                    label = "Ventas Directas",
                    isSelected = currentRoute == Screen.VentasDirectas.route,
                    onClick = {
                        onNavigate(Screen.VentasDirectas.route)
                        onCloseDrawer()
                    }
                )

                DrawerMenuItem(
                    icon = Icons.Default.Assignment,
                    label = "Gestión de Pedidos",
                    isSelected = currentRoute == Screen.GestionPedidos.route,
                    onClick = {
                        onNavigate(Screen.GestionPedidos.route)
                        onCloseDrawer()
                    }
                )
            }

            Divider(modifier = Modifier.padding(vertical = 8.dp))

            DrawerMenuItem(
                icon = Icons.Default.ExitToApp,
                label = "Cerrar Sesión",
                isSelected = false,
                onClick = {
                    onSignOut()
                    onCloseDrawer()
                }
            )
        }

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // Contacto siempre disponible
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
    onClick: () -> Unit,
    badgeCount: Int = 0
) {
    val backgroundColor = if (isSelected) RosaSuave else CremaPastel
    val contentColor = if (isSelected) Chocolate else Chocolate.copy(alpha = 0.7f)

    Row(
        modifier = androidx.compose.ui.Modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Mostrar badge si hay items en el carrito
        if (badgeCount > 0) {
            BadgedBox(
                badge = {
                    Badge(
                        containerColor = RosaSuave,
                        contentColor = Chocolate
                    ) {
                        Text(
                            text = badgeCount.toString(),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = contentColor,
                    modifier = androidx.compose.ui.Modifier.size(24.dp)
                )
            }
        } else {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = contentColor,
                modifier = androidx.compose.ui.Modifier.size(24.dp)
            )
        }

        Spacer(modifier = androidx.compose.ui.Modifier.width(16.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = contentColor
        )
    }
}
