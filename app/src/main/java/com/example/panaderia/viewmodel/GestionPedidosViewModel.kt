package com.example.panaderia.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.PedidoData
import com.example.panaderia.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class GestionPedidosViewModel : ViewModel() {
    companion object {
        private const val TAG = "GestionPedidosVM"
    }

    private val apiService = RetrofitClient.apiService

    private val _pedidos = MutableStateFlow<List<PedidoData>>(emptyList())
    val pedidos: StateFlow<List<PedidoData>> = _pedidos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage.asStateFlow()

    fun cargarTodosPedidos() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            Log.d(TAG, "Cargando todos los pedidos...")

            try {
                val response = apiService.obtenerPedidos()
                _pedidos.value = response.pedidos ?: emptyList()
                Log.d(TAG, "✅ Pedidos cargados: ${_pedidos.value.size}")
            } catch (e: HttpException) {
                val errorMsg = "Error HTTP ${e.code()}: ${e.message()}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: IOException) {
                val errorMsg = "Error de conexión"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: Exception) {
                val errorMsg = "Error: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun cambiarEstadoPedido(pedidoId: Int, nuevoEstado: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            Log.d(TAG, "Cambiando estado del pedido $pedidoId a $nuevoEstado...")

            try {
                apiService.actualizarEstadoPedido(pedidoId.toString(), mapOf("estado" to nuevoEstado))
                _successMessage.value = "Estado actualizado a: $nuevoEstado"
                Log.d(TAG, "✅ Estado actualizado exitosamente")

                // Recargar pedidos
                cargarTodosPedidos()
            } catch (e: HttpException) {
                val errorMsg = "Error al actualizar estado: ${e.code()}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: IOException) {
                _error.value = "Error de conexión"
            } catch (e: Exception) {
                _error.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetMessages() {
        _error.value = null
        _successMessage.value = null
    }
}

