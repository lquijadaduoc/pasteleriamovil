package com.example.panaderia.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.ui.theme.DoradoSuave
import com.example.panaderia.ui.theme.RosaSuave

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PanaderiaHeader(
    onMenuClick: () -> Unit = {},
    onCartClick: () -> Unit = {},
    showBanner: Boolean = true,
    cartItemCount: Int = 0
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = RosaSuave,
        shadowElevation = 4.dp
    ) {
        Column {
            // Barra superior con menú y carrito
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onMenuClick) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menú",
                        tint = Chocolate
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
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

                // Ícono del carrito con badge
                BadgedBox(
                    badge = {
                        if (cartItemCount > 0) {
                            Badge(
                                containerColor = Chocolate,
                                contentColor = RosaSuave
                            ) {
                                Text(
                                    text = if (cartItemCount > 99) "99+" else cartItemCount.toString(),
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                    }
                ) {
                    IconButton(onClick = onCartClick) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "Carrito",
                            tint = Chocolate
                        )
                    }
                }
            }

            // Banner de aniversario (opcional)
            if (showBanner) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(DoradoSuave)
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🎉 Celebrando 50 años de dulzura 🎉",
                        style = MaterialTheme.typography.titleMedium,
                        color = Chocolate,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
