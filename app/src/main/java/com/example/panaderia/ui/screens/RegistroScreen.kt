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
import com.example.panaderia.ui.components.*
import com.example.panaderia.ui.theme.*
import com.example.panaderia.utils.ValidationUtils

@Composable
fun RegistroScreen(
    onNavigateToLogin: () -> Unit = {},
    onRegister: (name: String, email: String, password: String, fechaNacimiento: String, codigoPromocional: String?) -> Unit = { _, _, _, _, _ -> },
    loading: Boolean = false,
    error: String? = null
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var codigoPromocional by remember { mutableStateOf("") }
    var attemptedRegister by remember { mutableStateOf(false) }

    // Validar todos los campos
    val nombreValido = ValidationUtils.isNotEmpty(nombre) && ValidationUtils.isOnlyLetters(nombre)
    val emailValido = ValidationUtils.isValidEmail(email)
    val passwordValido = ValidationUtils.isValidPassword(password)
    val passwordsCoinciden = ValidationUtils.passwordsMatch(password, confirmPassword) && confirmPassword.isNotEmpty()
    val edadValida = edad.isEmpty() || ValidationUtils.isValidAge(edad)

    val canRegister = nombreValido && emailValido && passwordValido && passwordsCoinciden && edadValida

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
                // Nombre completo con validación
                ValidatedNameField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = "Nombre Completo",
                    showError = attemptedRegister
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Email con validación
                ValidatedEmailField(
                    value = email,
                    onValueChange = { email = it },
                    showError = attemptedRegister
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Edad con validación
                ValidatedAgeField(
                    value = edad,
                    onValueChange = { edad = it },
                    showError = attemptedRegister
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Contraseña con validación
                ValidatedPasswordField(
                    value = password,
                    onValueChange = { password = it },
                    label = "Contraseña",
                    showError = attemptedRegister
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Confirmar contraseña
                ValidatedPasswordField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = "Confirmar Contraseña",
                    showError = attemptedRegister
                )

                if (attemptedRegister && confirmPassword.isNotEmpty() && !passwordsCoinciden) {
                    Text(
                        text = "Las contraseñas no coinciden",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Código promocional (opcional)
                OutlinedTextField(
                    value = codigoPromocional,
                    onValueChange = { codigoPromocional = it },
                    label = { Text("Código Promocional (opcional)") },
                    leadingIcon = {
                        Icon(Icons.Default.CardGiftcard, contentDescription = null, tint = Chocolate)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Chocolate,
                        focusedLabelColor = Chocolate
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Botón de registro
                Button(
                    onClick = {
                        attemptedRegister = true
                        if (canRegister) {
                            onRegister(nombre, email, password, edad, codigoPromocional.ifEmpty { null })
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
                            text = "Registrarse",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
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

        // Link a login
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "¿Ya tienes una cuenta? ",
                style = MaterialTheme.typography.bodyMedium,
                color = MarronOscuro
            )
            TextButton(onClick = onNavigateToLogin) {
                Text(
                    text = "Inicia Sesión",
                    color = RosaSuave,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun RegistroExitosoDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "✓",
                    style = MaterialTheme.typography.displayLarge,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "¡Registro Exitoso!",
                    color = Chocolate
                )
            }
        },
        text = {
            Text(
                text = "Tu cuenta ha sido creada exitosamente. Ya puedes iniciar sesión.",
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = Chocolate)
            ) {
                Text("Ir a Iniciar Sesión")
            }
        },
        containerColor = CremaPastel
    )
}
