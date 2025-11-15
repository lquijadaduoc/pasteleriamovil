package com.example.panaderia.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.model.VentaRequest
import com.example.panaderia.data.model.VentaItem
import com.example.panaderia.network.RetrofitClient
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class VentaItemCarrito(
    val producto: Producto,
    var cantidad: Int = 1
)

class VentasDirectasViewModel : ViewModel() {
    companion object {
        private const val TAG = "VentasDirectasVM"
    }

    private val apiService = RetrofitClient.apiService
    private val auth = FirebaseAuth.getInstance()

    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos.asStateFlow()

    private val _productosFiltrados = MutableStateFlow<List<Producto>>(emptyList())

    private val _carrito = MutableStateFlow<List<VentaItemCarrito>>(emptyList())
    val carrito: StateFlow<List<VentaItemCarrito>> = _carrito.asStateFlow()

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total.asStateFlow()

    private val _totalVentaRealizada = MutableStateFlow(0.0)
    val totalVentaRealizada: StateFlow<Double> = _totalVentaRealizada.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _ventaExitosa = MutableStateFlow(false)
    val ventaExitosa: StateFlow<Boolean> = _ventaExitosa.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _numeroVenta = MutableStateFlow<String?>(null)
    val numeroVenta: StateFlow<String?> = _numeroVenta.asStateFlow()

    fun cargarProductos() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                Log.d(TAG, "Cargando productos...")
                val resultado = apiService.getProductos()
                _productos.value = resultado
                _productosFiltrados.value = resultado
                Log.d(TAG, "Productos cargados: ${resultado.size}")
            } catch (e: Exception) {
                val errorMsg = "Error al cargar productos: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun buscarProductos(query: String) {
        _productos.value = if (query.isBlank()) {
            _productosFiltrados.value
        } else {
            _productosFiltrados.value.filter {
                it.nombre.contains(query, ignoreCase = true) ||
                it.codigo.contains(query, ignoreCase = true)
            }
        }
    }

    fun agregarAlCarrito(producto: Producto) {
        val currentCarrito = _carrito.value.toMutableList()
        val existingItem = currentCarrito.find { it.producto.id == producto.id }

        if (existingItem != null) {
            existingItem.cantidad++
        } else {
            currentCarrito.add(VentaItemCarrito(producto, 1))
        }

        _carrito.value = currentCarrito
        calcularTotal()
    }

    fun incrementarCantidad(productoId: Int) {
        val currentCarrito = _carrito.value.toMutableList()
        currentCarrito.find { it.producto.id == productoId }?.cantidad?.let { cantidad ->
            currentCarrito.find { it.producto.id == productoId }?.cantidad = cantidad + 1
        }
        _carrito.value = currentCarrito
        calcularTotal()
    }

    fun decrementarCantidad(productoId: Int) {
        val currentCarrito = _carrito.value.toMutableList()
        val item = currentCarrito.find { it.producto.id == productoId }

        if (item != null) {
            if (item.cantidad > 1) {
                item.cantidad--
            } else {
                currentCarrito.remove(item)
            }
        }

        _carrito.value = currentCarrito
        calcularTotal()
    }

    fun eliminarDelCarrito(productoId: Int) {
        _carrito.value = _carrito.value.filter { it.producto.id != productoId }
        calcularTotal()
    }

    private fun calcularTotal() {
        _total.value = _carrito.value.sumOf {
            (it.producto.precio ?: 0.0) * it.cantidad
        }
    }

    fun registrarVenta(clienteNombre: String, metodoPago: String = "EFECTIVO") {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val userEmail = auth.currentUser?.email
                val nombreFinal = clienteNombre.ifBlank { "Cliente Mostrador" }

                Log.d(TAG, "Registrando venta para: $nombreFinal, método: $metodoPago")

                // Convertir items al formato esperado por la API de ventas
                val ventaItems = _carrito.value.map { item ->
                    VentaItem(
                        productId = item.producto.id,
                        cantidad = item.cantidad,
                        mensajePersonalizado = null
                    )
                }

                val ventaRequest = VentaRequest(
                    emailCliente = userEmail,
                    nombreCliente = nombreFinal,
                    metodoPago = metodoPago,
                    observaciones = "Venta directa en mostrador",
                    items = ventaItems
                )

                val response = apiService.crearVenta(ventaRequest)

                Log.d(TAG, "Respuesta de venta: success=${response.success}, message=${response.message}")
                Log.d(TAG, "Datos de venta: ${response.venta}")

                if (response.success && response.venta != null) {
                    _numeroVenta.value = response.venta.numeroVenta
                    _totalVentaRealizada.value = response.venta.total
                    _ventaExitosa.value = true

                    Log.d(TAG, "Venta exitosa #${response.venta.numeroVenta}, Total: ${response.venta.total}")

                    // Limpiar carrito
                    _carrito.value = emptyList()
                    _total.value = 0.0
                } else {
                    val errorMsg = response.message.ifBlank { "Error desconocido al registrar la venta" }
                    Log.e(TAG, "Error en respuesta: $errorMsg")
                    _error.value = errorMsg
                }
            } catch (e: HttpException) {
                val errorBody = try {
                    e.response()?.errorBody()?.string()
                } catch (_: Exception) {
                    null
                }
                val errorMsg = "Error HTTP ${e.code()}: ${errorBody ?: e.message()}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: IOException) {
                val errorMsg = "Error de conexión: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = "No se pudo conectar con el servidor"
            } catch (e: Exception) {
                val errorMsg = "Error inesperado al registrar la venta: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetVenta() {
        _ventaExitosa.value = false
        _error.value = null
        _numeroVenta.value = null
        _totalVentaRealizada.value = 0.0
    }
}
