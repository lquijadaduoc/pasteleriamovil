package com.example.panaderia.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.Producto
import com.example.panaderia.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class MantenedorProductosViewModel : ViewModel() {
    companion object {
        private const val TAG = "MantenedorProductosVM"
    }

    private val apiService = RetrofitClient.apiService

    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarProductos() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                Log.d(TAG, "Cargando productos desde API...")
                val resultado = apiService.getProductos()
                _productos.value = resultado
                Log.d(TAG, "Productos cargados exitosamente: ${resultado.size} productos")
            } catch (e: HttpException) {
                val errorMsg = "Error HTTP ${e.code()}: ${e.message()}"
                Log.e(TAG, errorMsg, e)
                val errorBody = try {
                    e.response()?.errorBody()?.string()
                } catch (_: Exception) {
                    null
                }
                _error.value = if (errorBody != null) {
                    "Error al cargar productos (${e.code()}): $errorBody"
                } else {
                    errorMsg
                }
                _productos.value = emptyList()
            } catch (e: IOException) {
                val errorMsg = "Error de conexión: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = "No se pudo conectar con el servidor. Verifica tu conexión a internet."
                _productos.value = emptyList()
            } catch (e: Exception) {
                val errorMsg = "Error inesperado: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
                _productos.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun crearProducto(producto: Producto) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                Log.d(TAG, "Creando producto: ${producto.nombre}")
                apiService.crearProducto(producto)
                Log.d(TAG, "Producto creado exitosamente")
                cargarProductos()
            } catch (e: HttpException) {
                val errorBody = try {
                    e.response()?.errorBody()?.string()
                } catch (_: Exception) {
                    null
                }
                val errorMsg = "Error al crear producto (${e.code()}): ${errorBody ?: e.message()}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: IOException) {
                val errorMsg = "Error de conexión al crear producto"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: Exception) {
                val errorMsg = "Error al crear producto: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun actualizarProducto(producto: Producto) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                Log.d(TAG, "Actualizando producto ID ${producto.id}: ${producto.nombre}")
                apiService.actualizarProducto(producto.id, producto)
                Log.d(TAG, "Producto actualizado exitosamente")
                cargarProductos()
            } catch (e: HttpException) {
                val errorBody = try {
                    e.response()?.errorBody()?.string()
                } catch (_: Exception) {
                    null
                }
                val errorMsg = "Error al actualizar producto (${e.code()}): ${errorBody ?: e.message()}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: IOException) {
                val errorMsg = "Error de conexión al actualizar producto"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: Exception) {
                val errorMsg = "Error al actualizar producto: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun eliminarProducto(productoId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                Log.d(TAG, "Eliminando producto ID: $productoId")
                apiService.eliminarProducto(productoId)
                Log.d(TAG, "Producto eliminado exitosamente")
                cargarProductos()
            } catch (e: HttpException) {
                val errorBody = try {
                    e.response()?.errorBody()?.string()
                } catch (_: Exception) {
                    null
                }
                val errorMsg = "Error al eliminar producto (${e.code()}): ${errorBody ?: e.message()}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: IOException) {
                val errorMsg = "Error de conexión al eliminar producto"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } catch (e: Exception) {
                val errorMsg = "Error al eliminar producto: ${e.message}"
                Log.e(TAG, errorMsg, e)
                _error.value = errorMsg
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetError() {
        _error.value = null
    }
}
