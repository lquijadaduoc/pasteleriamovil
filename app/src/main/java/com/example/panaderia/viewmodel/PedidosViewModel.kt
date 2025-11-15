package com.example.panaderia.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.PedidoData
import com.example.panaderia.data.repository.OrderRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PedidosViewModel : ViewModel() {
    companion object {
        private const val TAG = "PedidosViewModel"
    }

    private val orderRepository = OrderRepository()
    private val auth = FirebaseAuth.getInstance()

    private val _pedidos = MutableStateFlow<List<PedidoData>>(emptyList())
    val pedidos: StateFlow<List<PedidoData>> = _pedidos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarPedidos() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val userEmail = auth.currentUser?.email
                if (userEmail != null) {
                    Log.d(TAG, "Cargando pedidos para usuario: $userEmail")

                    val result = orderRepository.obtenerPedidosUsuario(userEmail)

                    result.onSuccess { pedidos ->
                        _pedidos.value = pedidos
                        Log.d(TAG, "Pedidos cargados exitosamente: ${pedidos.size} pedidos")
                    }.onFailure { error ->
                        val errorMsg = error.message ?: "Error desconocido"
                        Log.e(TAG, "Error al cargar pedidos: $errorMsg", error)
                        _error.value = errorMsg
                        _pedidos.value = emptyList()
                    }
                } else {
                    _pedidos.value = emptyList()
                    _error.value = "Usuario no autenticado"
                    Log.w(TAG, "No hay usuario autenticado")
                }
            } catch (e: Exception) {
                val errorMsg = "Error inesperado: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
                _pedidos.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetError() {
        _error.value = null
    }
}
