package com.example.panaderia.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panaderia.data.model.Categoria
import com.example.panaderia.data.model.Producto
import com.example.panaderia.data.repository.CategoriaRepository
import com.example.panaderia.data.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoriaProductosViewModel : ViewModel() {

    private val productoRepository = ProductoRepository()
    private val categoriaRepository = CategoriaRepository()

    private val _categoria = MutableStateFlow<Categoria?>(null)
    val categoria: StateFlow<Categoria?> = _categoria.asStateFlow()

    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun cargarProductosPorCategoria(categoriaId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _categoria.value = categoriaRepository.obtenerCategoriaPorId(categoriaId)
                _productos.value = productoRepository.obtenerProductosPorCategoria(categoriaId)
            } finally {
                _isLoading.value = false
            }
        }
    }
}

