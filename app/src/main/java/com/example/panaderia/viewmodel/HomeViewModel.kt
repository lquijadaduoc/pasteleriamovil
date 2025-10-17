package com.example.panaderia.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.repository.ProductoRepository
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

    init {
        cargarProductosDestacados()
    }

    private fun cargarProductosDestacados() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _productosDestacados.value = repository.obtenerProductosDestacados()
            } finally {
                _isLoading.value = false
            }
        }
    }
}

