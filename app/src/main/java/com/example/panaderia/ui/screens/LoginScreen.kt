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
import com.example.panaderia.ui.components.ValidatedEmailField
import com.example.panaderia.ui.components.ValidatedPasswordField
import com.example.panaderia.ui.theme.*
import com.example.panaderia.utils.ValidationUtils

@Composable
fun LoginScreen(
    onNavigateToRegistro: () -> Unit = {},
    onLogin: (email: String, password: String) -> Unit = { _, _ -> },
    onGoogleSignIn: () -> Unit = {},
    loading: Boolean = false,
    error: String? = null
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }
    var attemptedLogin by remember { mutableStateOf(false) }

    // Validar si puede hacer login
    val canLogin = ValidationUtils.isValidEmail(email) && ValidationUtils.isValidPassword(password)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        // Logo/Header
        Text(
            text = "🎂",
            style = MaterialTheme.typography.displayLarge.copy(
                fontSize = MaterialTheme.typography.displayLarge.fontSize * 1.5f
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Bienvenido de Vuelta",
            style = MaterialTheme.typography.displaySmall,
            color = Chocolate,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Inicia sesión para continuar",
            style = MaterialTheme.typography.bodyLarge,
            color = MarronOscuro,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Formulario de login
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
                // Email con validación
                ValidatedEmailField(
                    value = email,
                    onValueChange = { email = it },
                    showError = attemptedLogin
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Contraseña con validación
                ValidatedPasswordField(
                    value = password,
                    onValueChange = { password = it },
                    showError = attemptedLogin
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Recordar sesión
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = rememberMe,
                            onCheckedChange = { rememberMe = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = Chocolate,
                                uncheckedColor = Chocolate
                            )
                        )
                        Text(
                            text = "Recordarme",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Chocolate
                        )
                    }

                    TextButton(onClick = { /* TODO: Implementar recuperar contraseña */ }) {
                        Text(
                            text = "¿Olvidaste tu contraseña?",
                            color = RosaSuave,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Botón de Login
                Button(
                    onClick = {
                        attemptedLogin = true
                        if (canLogin) {
                            onLogin(email, password)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Chocolate
                    ),
                    shape = RoundedCornerShape(12.dp),
                    enabled = !loading
                ) {
                    if (loading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = CremaPastel
                        )
                    } else {
                        Text(
                            text = "Iniciar Sesión",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Divider
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Divider(modifier = Modifier.weight(1f), color = MarronOscuro.copy(alpha = 0.3f))
                    Text(
                        text = "O continúa con",
                        modifier = Modifier.padding(horizontal = 8.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MarronOscuro
                    )
                    Divider(modifier = Modifier.weight(1f), color = MarronOscuro.copy(alpha = 0.3f))
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Botón de Google Sign-In
                OutlinedButton(
                    onClick = onGoogleSignIn,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = Chocolate
                    ),
                    shape = RoundedCornerShape(12.dp),
                    enabled = !loading
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = null,
                        tint = Chocolate
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Continuar con Google",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mostrar error si existe
        error?.let { errorMessage ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = errorMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Link a registro
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "¿No tienes una cuenta? ",
                style = MaterialTheme.typography.bodyMedium,
                color = MarronOscuro
            )
            TextButton(onClick = onNavigateToRegistro) {
                Text(
                    text = "Regístrate",
                    color = RosaSuave,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
