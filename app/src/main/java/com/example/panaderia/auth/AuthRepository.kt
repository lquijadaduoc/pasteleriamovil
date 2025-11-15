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

                // Guardar metadata en Firestore
                val userMap = hashMapOf(
                    "uid" to it.uid,
                    "name" to name,
                    "email" to email,
                    "fechaNacimiento" to fechaNacimiento,
                    "promoCode" to (promoCode ?: ""),
                    "role" to "user"
                )
                db.collection("users").document(it.uid).set(userMap).await()
            }
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signInWithEmail(email: String, password: String): Result<FirebaseUser?> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            Result.success(result.user)
        } catch (e: Exception) {
            Result.failure(e)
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
                    val userMap = hashMapOf(
                        "uid" to it.uid,
                        "name" to (it.displayName ?: ""),
                        "email" to (it.email ?: ""),
                        "role" to "user"
                    )
                    db.collection("users").document(it.uid).set(userMap).await()
                }
            }
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun signOut() {
        auth.signOut()
    }

    suspend fun getUserRole(uid: String): Result<String> {
        return try {
            val doc = db.collection("users").document(uid).get().await()
            if (doc.exists()) {
                val role = doc.getString("role") ?: "user"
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
                val name = doc.getString("name") ?: "Usuario"
                Result.success(name)
            } else {
                Result.success("Usuario")
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
