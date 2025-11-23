package com.example.panaderia.auth

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.local.PreferencesManager
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AuthRepository(application.applicationContext)
    private val prefsManager = PreferencesManager(application.applicationContext)

    private val _currentUser = MutableStateFlow<FirebaseUser?>(repository.currentUser())
    val currentUser: StateFlow<FirebaseUser?> = _currentUser

    private val _role = MutableStateFlow<String?>(null)
    val role: StateFlow<String?> = _role

    private val _userName = MutableStateFlow<String?>(null)
    val userName: StateFlow<String?> = _userName

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        // Restaurar sesión guardada si existe
        restaurarSesion()
    }

    /**
     * Restaura la sesión guardada desde SharedPreferences
     */
    private fun restaurarSesion() {
        if (prefsManager.estaLogueado() && prefsManager.obtenerRecordarSesion()) {
            _userName.value = prefsManager.obtenerNombre()
            _role.value = prefsManager.obtenerRol()
            refreshUser()
        }
    }

    fun refreshUser() {
        _currentUser.value = repository.currentUser()
        viewModelScope.launch {
            _currentUser.value?.uid?.let { uid ->
                val roleResult = repository.getUserRole(uid)
                if (roleResult.isSuccess) {
                    _role.value = roleResult.getOrNull() ?: "user"
                } else {
                    _role.value = "user"
                }

                val nameResult = repository.getUserName(uid)
                if (nameResult.isSuccess) {
                    _userName.value = nameResult.getOrNull()
                }

                // Guardar sesión localmente
                _currentUser.value?.email?.let { email ->
                    prefsManager.guardarSesion(
                        userId = uid,
                        email = email,
                        nombre = _userName.value ?: "",
                        rol = _role.value ?: "CLIENTE"
                    )
                }
            }
        }
    }

    fun signOut() {
        repository.signOut()
        _currentUser.value = null
        _role.value = null
        _userName.value = null

        // Cerrar sesión local (mantiene carrito)
        prefsManager.cerrarSesion()
    }

    fun registerWithEmail(name: String, email: String, password: String, fechaNacimiento: String, promoCode: String?) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            val res = repository.registerWithEmail(name, email, password, fechaNacimiento, promoCode)
            if (res.isSuccess) {
                _currentUser.value = res.getOrNull()
                _currentUser.value?.uid?.let { uid ->
                    val roleResult = repository.getUserRole(uid)
                    if (roleResult.isSuccess) _role.value = roleResult.getOrNull()

                    val nameResult = repository.getUserName(uid)
                    if (nameResult.isSuccess) _userName.value = nameResult.getOrNull()
                }
            } else {
                _error.value = res.exceptionOrNull()?.localizedMessage
            }
            _loading.value = false
        }
    }

    fun signInWithEmail(email: String, password: String) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            val res = repository.signInWithEmail(email, password)
            if (res.isSuccess) {
                _currentUser.value = res.getOrNull()
                _currentUser.value?.uid?.let { uid ->
                    val roleResult = repository.getUserRole(uid)
                    if (roleResult.isSuccess) _role.value = roleResult.getOrNull()

                    val nameResult = repository.getUserName(uid)
                    if (nameResult.isSuccess) _userName.value = nameResult.getOrNull()

                    // Guardar sesión localmente
                    prefsManager.guardarSesion(
                        userId = uid,
                        email = email,
                        nombre = _userName.value ?: "",
                        rol = _role.value ?: "CLIENTE"
                    )
                }
            } else {
                _error.value = res.exceptionOrNull()?.localizedMessage
            }
            _loading.value = false
        }
    }

    fun signInWithGoogle(idToken: String) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            val res = repository.signInWithGoogle(idToken)
            if (res.isSuccess) {
                _currentUser.value = res.getOrNull()
                _currentUser.value?.uid?.let { uid ->
                    val roleResult = repository.getUserRole(uid)
                    if (roleResult.isSuccess) _role.value = roleResult.getOrNull()

                    val nameResult = repository.getUserName(uid)
                    if (nameResult.isSuccess) _userName.value = nameResult.getOrNull()
                }
            } else {
                _error.value = res.exceptionOrNull()?.localizedMessage
            }
            _loading.value = false
        }
    }
}
