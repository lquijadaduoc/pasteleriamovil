package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.panaderia.ui.theme.*

@Composable
fun RegistroScreen(
    onNavigateToLogin: () -> Unit = {}
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var fechaNacimiento by remember { mutableStateOf("") }
    var codigoPromocional by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    // Estados de validación
    var nombreError by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }
    var confirmPasswordError by remember { mutableStateOf("") }
    var fechaNacimientoError by remember { mutableStateOf("") }

    // Estado del modal de éxito
    var showSuccessDialog by remember { mutableStateOf(false) }

    // Modal de éxito
    if (showSuccessDialog) {
        RegistroExitosoDialog(
            onDismiss = {
                showSuccessDialog = false
                onNavigateToLogin()
            }
        )
    }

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
            text = "Crear Cuenta",
            style = MaterialTheme.typography.displaySmall,
            color = Chocolate,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Únete a la familia 1000 Sabores",
            style = MaterialTheme.typography.bodyLarge,
            color = MarronOscuro,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Formulario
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
                // Nombre completo
                OutlinedTextField(
                    value = nombre,
                    onValueChange = {
                        nombre = it
                        nombreError = ""
                    },
                    label = { Text("Nombre Completo") },
                    leadingIcon = {
                        Icon(Icons.Default.Person, contentDescription = null, tint = Chocolate)
                    },
                    isError = nombreError.isNotEmpty(),
                    supportingText = if (nombreError.isNotEmpty()) {
                        { Text(nombreError, color = MaterialTheme.colorScheme.error) }
                    } else null,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Email
                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        emailError = ""
                    },
                    label = { Text("Correo Electrónico") },
                    leadingIcon = {
                        Icon(Icons.Default.Email, contentDescription = null, tint = Chocolate)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    isError = emailError.isNotEmpty(),
                    supportingText = if (emailError.isNotEmpty()) {
                        { Text(emailError, color = MaterialTheme.colorScheme.error) }
                    } else null,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Fecha de nacimiento
                OutlinedTextField(
                    value = fechaNacimiento,
                    onValueChange = {
                        fechaNacimiento = it
                        fechaNacimientoError = ""
                    },
                    label = { Text("Fecha de Nacimiento (DD/MM/AAAA)") },
                    leadingIcon = {
                        Icon(Icons.Default.DateRange, contentDescription = null, tint = Chocolate)
                    },
                    isError = fechaNacimientoError.isNotEmpty(),
                    supportingText = if (fechaNacimientoError.isNotEmpty()) {
                        { Text(fechaNacimientoError, color = MaterialTheme.colorScheme.error) }
                    } else null,
                    placeholder = { Text("25/12/1990") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Contraseña
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        passwordError = ""
                    },
                    label = { Text("Contraseña") },
                    leadingIcon = {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = Chocolate)
                    },
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Default.Lock else Icons.Default.Lock,
                                contentDescription = if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                                tint = Chocolate
                            )
                        }
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    isError = passwordError.isNotEmpty(),
                    supportingText = if (passwordError.isNotEmpty()) {
                        { Text(passwordError, color = MaterialTheme.colorScheme.error) }
                    } else null,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Confirmar contraseña
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = {
                        confirmPassword = it
                        confirmPasswordError = ""
                    },
                    label = { Text("Confirmar Contraseña") },
                    leadingIcon = {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = Chocolate)
                    },
                    trailingIcon = {
                        IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                            Icon(
                                imageVector = if (confirmPasswordVisible) Icons.Default.Lock else Icons.Default.Lock,
                                contentDescription = if (confirmPasswordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                                tint = Chocolate
                            )
                        }
                    },
                    visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    isError = confirmPasswordError.isNotEmpty(),
                    supportingText = if (confirmPasswordError.isNotEmpty()) {
                        { Text(confirmPasswordError, color = MaterialTheme.colorScheme.error) }
                    } else null,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Código promocional
                OutlinedTextField(
                    value = codigoPromocional,
                    onValueChange = { codigoPromocional = it },
                    label = { Text("Código Promocional (Opcional)") },
                    leadingIcon = {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Chocolate)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "💡 Usa el código FELICES50 para obtener 10% de descuento de por vida",
                    style = MaterialTheme.typography.bodySmall,
                    color = GrisClaro,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botón de registro
        Button(
            onClick = {
                // Validar campos
                var isValid = true

                if (nombre.isBlank()) {
                    nombreError = "El nombre es requerido"
                    isValid = false
                }

                if (email.isBlank()) {
                    emailError = "El correo electrónico es requerido"
                    isValid = false
                } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    emailError = "Correo electrónico inválido"
                    isValid = false
                }

                if (fechaNacimiento.isBlank()) {
                    fechaNacimientoError = "La fecha de nacimiento es requerida"
                    isValid = false
                } else if (!fechaNacimiento.matches(Regex("\\d{2}/\\d{2}/\\d{4}"))) {
                    fechaNacimientoError = "Formato inválido (DD/MM/AAAA)"
                    isValid = false
                }

                if (password.isBlank()) {
                    passwordError = "La contraseña es requerida"
                    isValid = false
                } else if (password.length < 6) {
                    passwordError = "La contraseña debe tener al menos 6 caracteres"
                    isValid = false
                }

                if (confirmPassword.isBlank()) {
                    confirmPasswordError = "Debes confirmar tu contraseña"
                    isValid = false
                } else if (password != confirmPassword) {
                    confirmPasswordError = "Las contraseñas no coinciden"
                    isValid = false
                }

                if (isValid) {
                    // Mostrar modal de éxito
                    showSuccessDialog = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Chocolate,
                contentColor = CremaPastel
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Registrarse",
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Información de promociones
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = DoradoSuave
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "🎉 Beneficios al registrarte:",
                    style = MaterialTheme.typography.titleMedium,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "• 50% de descuento si tienes más de 50 años",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MarronOscuro
                )
                Text(
                    text = "• Torta gratis en tu cumpleaños (estudiantes Duoc UC)",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MarronOscuro
                )
                Text(
                    text = "• Acceso a promociones exclusivas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MarronOscuro
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun RegistroExitosoDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CremaPastel,
        shape = RoundedCornerShape(24.dp),
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "🎉",
                    style = MaterialTheme.typography.displayLarge,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "¡Registro Exitoso!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Chocolate,
                    textAlign = TextAlign.Center
                )
            }
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Tu cuenta ha sido creada con éxito",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MarronOscuro,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = RosaSuave
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "🎂 Bienvenido a",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MarronOscuro
                        )
                        Text(
                            text = "Pastelería 1000 Sabores",
                            style = MaterialTheme.typography.titleLarge,
                            color = Chocolate,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Ya puedes disfrutar de todos nuestros productos y promociones especiales",
                            style = MaterialTheme.typography.bodySmall,
                            color = MarronOscuro,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Chocolate,
                    contentColor = CremaPastel
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(
                    text = "Iniciar Sesión",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    )
}
