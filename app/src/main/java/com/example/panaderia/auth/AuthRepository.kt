package com.example.panaderia.auth

import android.app.Activity
import android.content.Context
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthRepository(private val context: Context) {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()

    fun currentUser(): FirebaseUser? = auth.currentUser

    suspend fun registerWithEmail(
        name: String,
        email: String,
        password: String,
        fechaNacimiento: String,
        promoCode: String?
    ): Result<FirebaseUser?> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user
            user?.let {
                // Actualizar el displayName del usuario en Firebase Auth
                val profileUpdates = com.google.firebase.auth.UserProfileChangeRequest.Builder()
                    .setDisplayName(name)
                    .build()
                it.updateProfile(profileUpdates).await()

                // Guardar metadata en Firestore con la estructura correcta
                val currentTime = com.google.firebase.Timestamp.now()
                val userMap = hashMapOf(
                    "activo" to true,
                    "apellido" to "",
                    "createdAt" to currentTime,
                    "displayName" to name,
                    "email" to email,
                    "fechaNacimiento" to fechaNacimiento,
                    "isAdmin" to false,
                    "lastLogin" to currentTime,
                    "nombre" to name,
                    "provider" to "email",
                    "telefono" to "",
                    "updatedAt" to currentTime,
                    "userType" to "user"
                )
                db.collection("users").document(it.uid).set(userMap).await()
            }
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(Exception(translateFirebaseError(e.message ?: "")))
        }
    }

    suspend fun signInWithEmail(email: String, password: String): Result<FirebaseUser?> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            // Actualizar lastLogin
            result.user?.let { user ->
                db.collection("users").document(user.uid)
                    .update("lastLogin", com.google.firebase.Timestamp.now())
                    .await()
            }
            Result.success(result.user)
        } catch (e: Exception) {
            Result.failure(Exception(translateFirebaseError(e.message ?: "")))
        }
    }

    private fun translateFirebaseError(errorMessage: String): String {
        return when {
            errorMessage.contains("no user record", ignoreCase = true) ||
            errorMessage.contains("user not found", ignoreCase = true) ->
                "No existe una cuenta con este correo electrónico"

            errorMessage.contains("wrong password", ignoreCase = true) ||
            errorMessage.contains("password is invalid", ignoreCase = true) ->
                "Contraseña incorrecta"

            errorMessage.contains("email already in use", ignoreCase = true) ->
                "Este correo electrónico ya está registrado"

            errorMessage.contains("weak password", ignoreCase = true) ->
                "La contraseña debe tener al menos 6 caracteres"

            errorMessage.contains("invalid email", ignoreCase = true) ||
            errorMessage.contains("badly formatted", ignoreCase = true) ->
                "El formato del correo electrónico no es válido"

            errorMessage.contains("network", ignoreCase = true) ||
            errorMessage.contains("connection", ignoreCase = true) ->
                "Error de conexión. Verifica tu conexión a internet"

            errorMessage.contains("too many requests", ignoreCase = true) ->
                "Demasiados intentos fallidos. Intenta de nuevo más tarde"

            errorMessage.contains("user disabled", ignoreCase = true) ->
                "Esta cuenta ha sido deshabilitada"

            errorMessage.contains("operation not allowed", ignoreCase = true) ->
                "Esta operación no está permitida"

            else -> "Error de autenticación: $errorMessage"
        }
    }

    suspend fun signInWithGoogle(idToken: String): Result<FirebaseUser?> {
        return try {
            val credential: AuthCredential = GoogleAuthProvider.getCredential(idToken, null)
            val result = auth.signInWithCredential(credential).await()
            // Si es primera vez, crear documento en Firestore
            val user = result.user
            user?.let {
                val doc = db.collection("users").document(it.uid).get().await()
                if (!doc.exists()) {
                    val currentTime = com.google.firebase.Timestamp.now()
                    val displayName = it.displayName ?: ""
                    val userMap = hashMapOf(
                        "activo" to true,
                        "apellido" to "",
                        "createdAt" to currentTime,
                        "displayName" to displayName,
                        "email" to (it.email ?: ""),
                        "fechaNacimiento" to null,
                        "isAdmin" to false,
                        "lastLogin" to currentTime,
                        "nombre" to displayName,
                        "provider" to "google",
                        "telefono" to "",
                        "updatedAt" to currentTime,
                        "userType" to "user"
                    )
                    db.collection("users").document(it.uid).set(userMap).await()
                } else {
                    // Actualizar lastLogin si ya existe
                    db.collection("users").document(it.uid)
                        .update("lastLogin", com.google.firebase.Timestamp.now())
                        .await()
                }
            }
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(Exception(translateFirebaseError(e.message ?: "")))
        }
    }

    fun signOut() {
        auth.signOut()
    }

    suspend fun getUserRole(uid: String): Result<String> {
        return try {
            val doc = db.collection("users").document(uid).get().await()
            if (doc.exists()) {
                val isAdmin = doc.getBoolean("isAdmin") ?: false
                val userType = doc.getString("userType") ?: "user"
                val role = if (isAdmin) "admin" else userType
                Result.success(role)
            } else {
                Result.success("user")
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserName(uid: String): Result<String> {
        return try {
            val doc = db.collection("users").document(uid).get().await()
            if (doc.exists()) {
                val nombre = doc.getString("nombre") ?: "Usuario"
                Result.success(nombre)
            } else {
                Result.success("Usuario")
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
