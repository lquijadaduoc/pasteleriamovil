package com.example.panaderia.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.ui.screens.Usuario
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class UsuariosViewModel : ViewModel() {
    private val firestore = FirebaseFirestore.getInstance()

    private val _usuarios = MutableStateFlow<List<Usuario>>(emptyList())
    val usuarios: StateFlow<List<Usuario>> = _usuarios.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarUsuarios() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                // Cargar desde la colección "users" que es la correcta
                val snapshot = firestore.collection("users").get().await()

                val usuariosList = snapshot.documents.mapNotNull { doc ->
                    try {
                        Usuario(
                            id = doc.id,
                            nombre = doc.getString("name") ?: "",
                            email = doc.getString("email") ?: "",
                            role = doc.getString("role") ?: "user",
                            telefono = "" // Firebase no tiene este campo, así que lo dejamos vacío
                        )
                    } catch (e: Exception) {
                        null
                    }
                }
                _usuarios.value = usuariosList

                if (_usuarios.value.isEmpty()) {
                    _error.value = "No se encontraron usuarios en Firebase"
                }
            } catch (e: Exception) {
                _error.value = "Error al cargar usuarios: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun crearUsuario(usuario: Usuario) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val usuarioData = hashMapOf(
                    "name" to usuario.nombre,
                    "email" to usuario.email,
                    "role" to usuario.role,
                    "fechaNacimiento" to "",
                    "promoCode" to "",
                    "uid" to ""
                )
                firestore.collection("users").add(usuarioData).await()
                cargarUsuarios()
            } catch (e: Exception) {
                _error.value = "Error al crear usuario: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun actualizarUsuario(usuario: Usuario) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val usuarioData = hashMapOf(
                    "name" to usuario.nombre,
                    "email" to usuario.email,
                    "role" to usuario.role
                )
                firestore.collection("users")
                    .document(usuario.id)
                    .update(usuarioData as Map<String, Any>)
                    .await()
                cargarUsuarios()
            } catch (e: Exception) {
                _error.value = "Error al actualizar usuario: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun eliminarUsuario(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                firestore.collection("users").document(id).delete().await()
                cargarUsuarios()
            } catch (e: Exception) {
                _error.value = "Error al eliminar usuario: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
