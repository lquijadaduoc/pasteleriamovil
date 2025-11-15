package com.example.panaderia.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.OrderRequest
import com.example.panaderia.data.model.PedidoItem
import com.example.panaderia.network.RetrofitClient
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class CheckoutViewModel : ViewModel() {
    companion object {
        private const val TAG = "CheckoutViewModel"
    }

    private val apiService = RetrofitClient.apiService
    private val auth = FirebaseAuth.getInstance()

    private val _isProcessing = MutableStateFlow(false)
    val isProcessing: StateFlow<Boolean> = _isProcessing.asStateFlow()

    private val _orderSuccess = MutableStateFlow(false)
    val orderSuccess: StateFlow<Boolean> = _orderSuccess.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _numeroPedido = MutableStateFlow<String?>(null)
    val numeroPedido: StateFlow<String?> = _numeroPedido.asStateFlow()

    private val _totalPedido = MutableStateFlow(0.0)
    val totalPedido: StateFlow<Double> = _totalPedido.asStateFlow()

    fun crearPedido(
        items: List<ItemCarrito>,
        direccion: String,
        telefono: String,
        notas: String,
        total: Double
    ) {
        viewModelScope.launch {
            _isProcessing.value = true
            _error.value = null

            try {
                val userEmail = auth.currentUser?.email
                if (userEmail == null) {
                    Log.e(TAG, "Error: Usuario no autenticado")
                    _error.value = "Usuario no autenticado"
                    return@launch
                }

                Log.d(TAG, "=== CREANDO PEDIDO ===")
                Log.d(TAG, "Usuario: $userEmail")
                Log.d(TAG, "Items: ${items.size} productos")
                Log.d(TAG, "Total esperado: $$total")

                // Convertir items al formato esperado por la API
                val pedidoItems = items.map { item ->
                    Log.d(TAG, "  - ${item.producto.nombre} x${item.cantidad} (ID: ${item.producto.id})")
                    PedidoItem(
                        productId = item.producto.id,
                        cantidad = item.cantidad,
                        mensajePersonalizado = item.mensajePersonalizado
                    )
                }

                // Calcular fecha de entrega (3 días hábiles desde hoy)
                val fechaEntrega = LocalDateTime.now().plusDays(3)
                    .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)

                Log.d(TAG, "Fecha de entrega: $fechaEntrega")

                // Construir observaciones con toda la información
                val observaciones = buildString {
                    append("Dirección: $direccion\n")
                    append("Teléfono: $telefono")
                    if (notas.isNotBlank()) {
                        append("\nNotas: $notas")
                    }
                }

                Log.d(TAG, "Observaciones: $observaciones")

                val orderRequest = OrderRequest(
                    emailUsuario = userEmail,
                    fechaEntrega = fechaEntrega,
                    observaciones = observaciones,
                    items = pedidoItems
                )

                Log.d(TAG, "Enviando request a API...")

                val response = apiService.crearPedido(orderRequest)

                Log.d(TAG, "Respuesta recibida:")
                Log.d(TAG, "  - success: ${response.success}")
                Log.d(TAG, "  - message: ${response.message}")
                Log.d(TAG, "  - pedido: ${response.pedido}")

                if (response.success && response.pedido != null) {
                    _numeroPedido.value = response.pedido.numeroPedido
                    _totalPedido.value = response.pedido.total
                    _orderSuccess.value = true

                    Log.d(TAG, "✅ PEDIDO CREADO EXITOSAMENTE")
                    Log.d(TAG, "  - Número: ${response.pedido.numeroPedido}")
                    Log.d(TAG, "  - Total: $${response.pedido.total}")
                    Log.d(TAG, "  - ID: ${response.pedido.id}")
                } else {
                    val errorMsg = response.message.ifBlank { "Error desconocido al crear el pedido" }
                    Log.e(TAG, "❌ Error en respuesta: $errorMsg")
                    _error.value = errorMsg
                }
            } catch (e: HttpException) {
                val errorBody = try {
                    e.response()?.errorBody()?.string()
                } catch (_: Exception) {
                    null
                }
                val errorMsg = "Error HTTP ${e.code()}: ${errorBody ?: e.message()}"
                Log.e(TAG, "❌ $errorMsg", e)
                _error.value = errorMsg
            } catch (e: IOException) {
                val errorMsg = "Error de conexión: ${e.message}"
                Log.e(TAG, "❌ $errorMsg", e)
                _error.value = "No se pudo conectar con el servidor. Verifica tu conexión."
            } catch (e: Exception) {
                val errorMsg = "Error inesperado: ${e.message}"
                Log.e(TAG, "❌ $errorMsg", e)
                _error.value = errorMsg
            } finally {
                _isProcessing.value = false
            }
        }
    }

    fun resetState() {
        _orderSuccess.value = false
        _error.value = null
        _numeroPedido.value = null
        _totalPedido.value = 0.0
    }
}
