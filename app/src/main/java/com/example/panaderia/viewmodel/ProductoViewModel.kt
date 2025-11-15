package com.example.panaderia.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductoViewModel : ViewModel() {

    private val repository = ProductoRepository()

    private val _producto = MutableStateFlow<Producto?>(null)
    val producto: StateFlow<Producto?> = _producto.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarProducto(productoId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                Log.d("ProductoViewModel", "Cargando producto por ID: $productoId")
                val prod = repository.obtenerProductoPorId(productoId)
                _producto.value = prod
                if (prod == null) {
                    _error.value = "Producto no encontrado (ID: $productoId)"
                    Log.w("ProductoViewModel", "Producto no encontrado con ID: $productoId")
                } else {
                    Log.d("ProductoViewModel", "Producto cargado: ${prod.nombre}")
                }
            } catch (e: Exception) {
                _error.value = "Error al cargar producto: ${e.message}"
                Log.e("ProductoViewModel", "Error cargando producto", e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun cargarProductoPorCodigo(codigo: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                Log.d("ProductoViewModel", "Cargando producto por código: $codigo")
                val prod = repository.obtenerProductoPorCodigo(codigo)
                _producto.value = prod
                if (prod == null) {
                    _error.value = "Producto no encontrado (Código: $codigo)"
                    Log.w("ProductoViewModel", "Producto no encontrado con código: $codigo")
                } else {
                    Log.d("ProductoViewModel", "Producto cargado: ${prod.nombre}")
                }
            } catch (e: Exception) {
                _error.value = "Error al cargar producto: ${e.message}"
                Log.e("ProductoViewModel", "Error cargando producto", e)
            } finally {
                _isLoading.value = false
            }
        }
    }
}
