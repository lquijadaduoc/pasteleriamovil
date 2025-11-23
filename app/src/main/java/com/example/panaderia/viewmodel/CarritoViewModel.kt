package com.example.panaderia.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.local.PreferencesManager
import com.example.panaderia.data.model.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ItemCarrito(
    val producto: Producto,
    val cantidad: Int = 1,
    val mensajePersonalizado: String? = null
)

class CarritoViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsManager = PreferencesManager(application.applicationContext)

    private val _items = MutableStateFlow<List<ItemCarrito>>(emptyList())
    val items: StateFlow<List<ItemCarrito>> = _items.asStateFlow()

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total.asStateFlow()

    init {
        // Cargar carrito guardado al inicializar
        cargarCarritoGuardado()
    }

    /**
     * Carga el carrito guardado desde SharedPreferences
     */
    private fun cargarCarritoGuardado() {
        viewModelScope.launch {
            val itemsGuardados = prefsManager.obtenerCarrito()
            val items = itemsGuardados.map { item ->
                ItemCarrito(
                    producto = Producto(
                        id = item.productoId,
                        nombre = item.nombre,
                        precio = item.precio,
                        imagen = item.imagen
                    ),
                    cantidad = item.cantidad
                )
            }
            _items.value = items
            calcularTotal()
        }
    }

    /**
     * Guarda el carrito actual en SharedPreferences
     */
    private fun guardarCarritoLocal() {
        viewModelScope.launch {
            val itemsParaGuardar = _items.value.map { item ->
                PreferencesManager.CarritoItem(
                    productoId = item.producto.id,
                    nombre = item.producto.nombre,
                    precio = item.producto.precio ?: 0.0,
                    cantidad = item.cantidad,
                    imagen = item.producto.imagen
                )
            }
            prefsManager.guardarCarrito(itemsParaGuardar)
        }
    }

    fun agregarProducto(producto: Producto, cantidad: Int = 1) {
        val existingItem = _items.value.find { it.producto.id == producto.id }

        val updatedItems = if (existingItem != null) {
            _items.value.map { item ->
                if (item.producto.id == producto.id) {
                    item.copy(cantidad = item.cantidad + cantidad)
                } else {
                    item
                }
            }
        } else {
            _items.value + ItemCarrito(producto, cantidad)
        }

        _items.value = updatedItems
        calcularTotal()
        guardarCarritoLocal() // Persistir cambios
    }

    fun eliminarProducto(productoId: Int) {
        _items.value = _items.value.filter { it.producto.id != productoId }
        calcularTotal()
        guardarCarritoLocal() // Persistir cambios
    }

    fun actualizarCantidad(productoId: Int, nuevaCantidad: Int) {
        if (nuevaCantidad <= 0) {
            eliminarProducto(productoId)
            return
        }

        val currentItems = _items.value.map { item ->
            if (item.producto.id == productoId) {
                item.copy(cantidad = nuevaCantidad)
            } else {
                item
            }
        }
        _items.value = currentItems
        calcularTotal()
        guardarCarritoLocal() // Persistir cambios
    }

    fun vaciarCarrito() {
        _items.value = emptyList()
        _total.value = 0.0
        prefsManager.limpiarCarrito() // Limpiar persistencia
    }

    private fun calcularTotal() {
        _total.value = _items.value.sumOf {
            (it.producto.precio ?: 0.0) * it.cantidad
        }
    }

    fun getCantidadTotal(): Int {
        return _items.value.sumOf { it.cantidad }
    }
}
