package com.example.panaderia.viewmodel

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

    fun cargarProducto(productoId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _producto.value = repository.obtenerProductoPorId(productoId)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun cargarProductoPorCodigo(codigo: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _producto.value = repository.obtenerProductoPorCodigo(codigo)
            } finally {
                _isLoading.value = false
            }
        }
    }
}
