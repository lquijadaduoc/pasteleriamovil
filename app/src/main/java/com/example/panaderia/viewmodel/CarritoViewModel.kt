package com.example.panaderia.viewmodel

import androidx.lifecycle.ViewModel
import com.example.panaderia.data.model.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ItemCarrito(
    val producto: Producto,
    val cantidad: Int = 1,
    val mensajePersonalizado: String? = null
)

class CarritoViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<ItemCarrito>>(emptyList())
    val items: StateFlow<List<ItemCarrito>> = _items.asStateFlow()

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total.asStateFlow()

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
    }

    fun eliminarProducto(productoId: Int) {
        _items.value = _items.value.filter { it.producto.id != productoId }
        calcularTotal()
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
    }

    fun vaciarCarrito() {
        _items.value = emptyList()
        _total.value = 0.0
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
