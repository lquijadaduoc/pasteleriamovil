package com.example.panaderia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panaderia.auth.AuthViewModel
import com.example.panaderia.ui.theme.*
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AuthTestScreen(
    authViewModel: AuthViewModel = viewModel()
) {
    val context = LocalContext.current
    val currentUser by authViewModel.currentUser.collectAsState()
    val role by authViewModel.role.collectAsState()
    val loading by authViewModel.loading.collectAsState()
    val error by authViewModel.error.collectAsState()

    // Estados para los formularios
    var showRegisterForm by remember { mutableStateOf(true) }

    // Campos de registro
    var registerName by remember { mutableStateOf("") }
    var registerEmail by remember { mutableStateOf("") }
    var registerPassword by remember { mutableStateOf("") }
    var registerFechaNacimiento by remember { mutableStateOf("") }
    var registerPromoCode by remember { mutableStateOf("") }

    // Campos de login
    var loginEmail by remember { mutableStateOf("") }
    var loginPassword by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        authViewModel.refreshUser()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaPastel)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "🧪 Prueba de Firebase Auth",
            style = MaterialTheme.typography.headlineMedium,
            color = Chocolate,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Estado actual del usuario
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (currentUser != null) DoradoSuave else RosaSuave
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Estado Actual:",
                    style = MaterialTheme.typography.titleMedium,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(8.dp))

                if (currentUser != null) {
                    Text(
                        text = "✅ Usuario logueado",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MarronOscuro
                    )
                    Text(
                        text = "Email: ${currentUser?.email}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MarronOscuro
                    )
                    Text(
                        text = "UID: ${currentUser?.uid}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MarronOscuro
                    )
                    role?.let {
                        Text(
                            text = "Rol: $it",
                            style = MaterialTheme.typography.bodySmall,
                            color = MarronOscuro
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { authViewModel.signOut() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Chocolate
                        )
                    ) {
                        Text("Cerrar Sesión")
                    }
                } else {
                    Text(
                        text = "❌ No hay usuario logueado",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MarronOscuro
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mostrar errores
        error?.let { errorMsg ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = "Error: $errorMsg",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Botones para alternar entre registro y login
        if (currentUser == null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { showRegisterForm = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (showRegisterForm) Chocolate else GrisClaro
                    )
                ) {
                    Text("Registro")
                }

                Button(
                    onClick = { showRegisterForm = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!showRegisterForm) Chocolate else GrisClaro
                    )
                ) {
                    Text("Login")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (showRegisterForm) {
                // Formulario de registro
                RegisterForm(
                    name = registerName,
                    email = registerEmail,
                    password = registerPassword,
                    fechaNacimiento = registerFechaNacimiento,
                    promoCode = registerPromoCode,
                    onNameChange = { registerName = it },
                    onEmailChange = { registerEmail = it },
                    onPasswordChange = { registerPassword = it },
                    onFechaNacimientoChange = { registerFechaNacimiento = it },
                    onPromoCodeChange = { registerPromoCode = it },
                    onRegister = {
                        authViewModel.registerWithEmail(
                            registerName,
                            registerEmail,
                            registerPassword,
                            registerFechaNacimiento,
                            registerPromoCode.takeIf { it.isNotBlank() }
                        )
                    },
                    loading = loading
                )
            } else {
                // Formulario de login
                LoginForm(
                    email = loginEmail,
                    password = loginPassword,
                    onEmailChange = { loginEmail = it },
                    onPasswordChange = { loginPassword = it },
                    onLogin = {
                        authViewModel.signInWithEmail(loginEmail, loginPassword)
                    },
                    loading = loading
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Diagnóstico de Firebase
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "🔍 Diagnóstico Firebase:",
                    style = MaterialTheme.typography.titleMedium,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(8.dp))

                val firebaseApp = FirebaseApp.getInstance()
                val firebaseAuth = FirebaseAuth.getInstance()

                Text(
                    text = "• Proyecto ID: ${firebaseApp.options.projectId ?: "No configurado"}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MarronOscuro
                )
                Text(
                    text = "• App ID: ${firebaseApp.options.applicationId}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MarronOscuro
                )
                Text(
                    text = "• Auth instancia: ${if (firebaseAuth != null) "✅ OK" else "❌ Error"}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MarronOscuro
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Si ves el error 'This operation is not allowed', significa que necesitas habilitar Email/Password en Firebase Console → Authentication → Sign-in method",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        // Datos de prueba sugeridos
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "💡 Datos de prueba sugeridos:",
                    style = MaterialTheme.typography.titleMedium,
                    color = Chocolate
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "• Nombre: Juan Pérez\n• Email: juan.perez@test.com\n• Contraseña: 123456\n• Fecha Nacimiento: 15/03/1990\n• Código Promo: FELICES50",
                    style = MaterialTheme.typography.bodySmall,
                    color = MarronOscuro
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            if (showRegisterForm) {
                                registerName = "Juan Pérez"
                                registerEmail = "juan.perez@test.com"
                                registerPassword = "123456"
                                registerFechaNacimiento = "15/03/1990"
                                registerPromoCode = "FELICES50"
                            } else {
                                loginEmail = "juan.perez@test.com"
                                loginPassword = "123456"
                            }
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DoradoSuave,
                            contentColor = Chocolate
                        )
                    ) {
                        Text("Usar datos de prueba", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
fun RegisterForm(
    name: String,
    email: String,
    password: String,
    fechaNacimiento: String,
    promoCode: String,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onFechaNacimientoChange: (String) -> Unit,
    onPromoCodeChange: (String) -> Unit,
    onRegister: () -> Unit,
    loading: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "📝 Registrar Usuario",
                style = MaterialTheme.typography.titleLarge,
                color = Chocolate
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                label = { Text("Nombre completo") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = password,
                onValueChange = onPasswordChange,
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = fechaNacimiento,
                onValueChange = onFechaNacimientoChange,
                label = { Text("Fecha Nacimiento (DD/MM/AAAA)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = promoCode,
                onValueChange = onPromoCodeChange,
                label = { Text("Código promocional (opcional)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onRegister,
                modifier = Modifier.fillMaxWidth(),
                enabled = !loading && name.isNotBlank() && email.isNotBlank() && password.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Chocolate
                )
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = CremaPastel
                    )
                } else {
                    Text("Registrar Usuario")
                }
            }
        }
    }
}

@Composable
fun LoginForm(
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogin: () -> Unit,
    loading: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "🔐 Iniciar Sesión",
                style = MaterialTheme.typography.titleLarge,
                color = Chocolate
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = password,
                onValueChange = onPasswordChange,
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onLogin,
                modifier = Modifier.fillMaxWidth(),
                enabled = !loading && email.isNotBlank() && password.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Chocolate
                )
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = CremaPastel
                    )
                } else {
                    Text("Iniciar Sesión")
                }
            }
        }
    }
}
