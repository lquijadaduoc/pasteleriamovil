package com.example.panaderia.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class DashboardStats(
    val totalPedidosHoy: Int = 0,
    val ventasHoy: Double = 0.0,
    val totalProductos: Int = 0,
    val pedidosPendientes: Int = 0,
    val ventasMes: Double = 0.0,
    val totalPedidos: Int = 0
)

class DashboardViewModel : ViewModel() {
    companion object {
        private const val TAG = "DashboardViewModel"
    }

    private val apiService = RetrofitClient.apiService

    private val _stats = MutableStateFlow(DashboardStats())
    val stats: StateFlow<DashboardStats> = _stats.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarEstadisticas() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            Log.d(TAG, "=== CARGANDO ESTADÍSTICAS DEL DASHBOARD ===")

            try {
                // Obtener todos los pedidos
                Log.d(TAG, "Obteniendo pedidos...")
                val pedidosResponse = try {
                    apiService.obtenerPedidos()
                } catch (e: HttpException) {
                    Log.w(TAG, "Error HTTP al obtener pedidos: ${e.code()}", e)
                    null
                } catch (e: IOException) {
                    Log.w(TAG, "Error de red al obtener pedidos", e)
                    null
                } catch (e: Exception) {
                    Log.w(TAG, "Error al obtener pedidos: ${e.message}", e)
                    null
                }

                val pedidos = pedidosResponse?.pedidos ?: emptyList()
                Log.d(TAG, "Pedidos obtenidos: ${pedidos.size}")

                // Obtener ventas del día
                Log.d(TAG, "Obteniendo ventas del día...")
                val ventasResponse = try {
                    apiService.ventasHoy()
                } catch (e: HttpException) {
                    Log.w(TAG, "Error HTTP al obtener ventas: ${e.code()}", e)
                    null
                } catch (e: IOException) {
                    Log.w(TAG, "Error de red al obtener ventas", e)
                    null
                } catch (e: Exception) {
                    Log.w(TAG, "Error al obtener ventas: ${e.message}", e)
                    null
                }

                val ventasHoyList = ventasResponse?.ventas ?: emptyList()
                Log.d(TAG, "Ventas de hoy obtenidas: ${ventasHoyList.size}")

                // Obtener productos
                Log.d(TAG, "Obteniendo productos...")
                val productos = try {
                    apiService.getProductos()
                } catch (e: HttpException) {
                    Log.w(TAG, "Error HTTP al obtener productos: ${e.code()}", e)
                    emptyList()
                } catch (e: IOException) {
                    Log.w(TAG, "Error de red al obtener productos", e)
                    emptyList()
                } catch (e: Exception) {
                    Log.w(TAG, "Error al obtener productos: ${e.message}", e)
                    emptyList()
                }

                Log.d(TAG, "Productos obtenidos: ${productos.size}")

                // Calcular estadísticas de pedidos
                var pedidosHoy = 0
                var pedidosPendientes = 0
                var ventasMes = 0.0

                pedidos.forEach { pedido ->
                    // Contar pedidos pendientes
                    val estadoLower = pedido.estado.lowercase()
                    if (estadoLower in listOf("pendiente", "recibido", "en_preparacion")) {
                        pedidosPendientes++
                    }

                    // Sumar ventas del mes (por ahora todos los pedidos)
                    ventasMes += pedido.total

                    // Para simplificar, contamos todos los pedidos como del día
                    pedidosHoy++
                }

                Log.d(TAG, "Pedidos del día: $pedidosHoy")
                Log.d(TAG, "Pedidos pendientes: $pedidosPendientes")

                // Calcular ventas del día
                val ventasHoyTotal = ventasHoyList.sumOf { it.total }

                Log.d(TAG, "Ventas del día: $$ventasHoyTotal")
                Log.d(TAG, "Ventas del mes: $$ventasMes")

                _stats.value = DashboardStats(
                    totalPedidosHoy = pedidosHoy,
                    ventasHoy = ventasHoyTotal,
                    totalProductos = productos.size,
                    pedidosPendientes = pedidosPendientes,
                    ventasMes = ventasMes,
                    totalPedidos = pedidos.size
                )

                Log.d(TAG, "✅ Estadísticas cargadas exitosamente")

            } catch (e: Exception) {
                val errorMsg = "Error al cargar estadísticas: ${e.message}"
                Log.e(TAG, "❌ $errorMsg", e)
                _error.value = errorMsg
            } finally {
                _isLoading.value = false
            }
        }
    }
}
