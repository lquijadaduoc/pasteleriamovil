package com.example.panaderia.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.model.TipoProducto
import com.example.panaderia.data.repository.ProductoRepository
import com.example.panaderia.network.ApiHealthStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository = ProductoRepository()

    private val _productosDestacados = MutableStateFlow<List<Producto>>(emptyList())
    val productosDestacados: StateFlow<List<Producto>> = _productosDestacados.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // Propiedades para DiagnosticoApiScreen
    private val _apiHealthStatus = MutableStateFlow<ApiHealthStatus?>(null)
    val apiHealthStatus: StateFlow<ApiHealthStatus?> = _apiHealthStatus.asStateFlow()

    private val _useOfflineMode = MutableStateFlow(false)
    val useOfflineMode: StateFlow<Boolean> = _useOfflineMode.asStateFlow()

    init {
        cargarProductosDestacados()
    }

    private fun cargarProductosDestacados() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val productos = repository.obtenerProductosDestacados()
                if (productos != null && productos.isNotEmpty()) {
                    _productosDestacados.value = productos
                    _useOfflineMode.value = false
                    _apiHealthStatus.value = ApiHealthStatus.HEALTHY
                } else {
                    throw Exception("API no disponible")
                }
            } catch (e: Exception) {
                _error.value = "No se pudieron cargar los productos. Mostrando productos de ejemplo."
                _useOfflineMode.value = true
                _apiHealthStatus.value = ApiHealthStatus.UNHEALTHY
                // Proporcionar datos de respaldo cuando la API no esté disponible
                _productosDestacados.value = getProductosEjemplo()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun reintentar() {
        cargarProductosDestacados()
    }

    private fun getProductosEjemplo(): List<Producto> {
        // Datos de ejemplo seguros cuando la API no está disponible
        return listOf(
            Producto(
                id = 1,
                codigo = "TCHO-001",
                nombre = "Torta de Chocolate Premium",
                descripcion = "Deliciosa torta de chocolate con cobertura de ganache",
                precio = 25000.0,
                categoria = "TORTAS_CIRCULARES",
                imagenUrl = "🍰",
                tipo = TipoProducto.TORTA,
                permitePersonalizacion = true
            ),
            Producto(
                id = 2,
                codigo = "TRED-002",
                nombre = "Pastel Red Velvet",
                descripcion = "Suave pastel red velvet con queso crema",
                precio = 28000.0,
                categoria = "TORTAS_CUADRADAS",
                imagenUrl = "🎂",
                tipo = TipoProducto.PASTEL,
                permitePersonalizacion = true
            ),
            Producto(
                id = 3,
                codigo = "CUP-003",
                nombre = "Cupcakes Variados",
                descripcion = "Set de 6 cupcakes con diferentes sabores",
                precio = 15000.0,
                categoria = "CUPCAKES",
                imagenUrl = "🧁",
                tipo = TipoProducto.POSTRE,
                permitePersonalizacion = false
            )
        )
    }
}
