package com.example.panaderia

import com.example.panaderia.data.repository.ProductoRepository
import org.junit.Test
import org.junit.Assert.*
import kotlinx.coroutines.runBlocking

/**
 * Pruebas unitarias para ProductoRepository
 * Valida operaciones de repositorio y filtrado de productos
 */
class ProductoRepositoryTest {

    @Test
    fun obtenerProductosDestacados_retornaListaNoVacia() = runBlocking {
        // Given
        val repository = ProductoRepository()

        // When
        val productos = repository.obtenerProductosDestacados()

        // Then
        assertTrue(productos.isNotEmpty())
        assertTrue(productos.size <= 6)
    }

    @Test
    fun buscarProductos_conQueryValida_retornaCoincidencias() = runBlocking {
        // Given
        val repository = ProductoRepository()
        val query = "Pan"

        // When
        val resultados = repository.buscarProductos(query)

        // Then
        assertTrue(resultados.isNotEmpty())
        assertTrue(resultados.any { it.nombre?.contains(query, ignoreCase = true) == true })
    }

    @Test
    fun buscarProductos_conQuerySinResultados_retornaListaVacia() = runBlocking {
        // Given
        val repository = ProductoRepository()
        val query = "ProductoInexistente12345"

        // When
        val resultados = repository.buscarProductos(query)

        // Then
        assertTrue(resultados.isEmpty())
    }

    @Test
    fun obtenerProductosPorCategoria_filtraCorrectamente() = runBlocking {
        // Given
        val repository = ProductoRepository()
        val categoriaId = "PT"

        // When
        val productos = repository.obtenerProductosPorCategoria(categoriaId)

        // Then
        assertTrue(productos.all { it.categoria == categoriaId })
    }

    @Test
    fun obtenerProductosPersonalizables_retornaSoloPersonalizables() = runBlocking {
        // Given
        val repository = ProductoRepository()

        // When
        val productos = repository.obtenerProductosPersonalizables()

        // Then
        assertTrue(productos.all { it.permitePersonalizacion == true })
    }

    @Test
    fun busquedaAvanzada_conFiltroCategoria_aplicaFiltroCorrectamente() = runBlocking {
        // Given
        val repository = ProductoRepository()
        val categoria = "TC"

        // When
        val productos = repository.busquedaAvanzada(categoria = categoria)

        // Then
        assertTrue(productos.all { it.categoria == categoria })
    }

    @Test
    fun busquedaAvanzada_conFiltroPersonalizable_aplicaFiltroCorrectamente() = runBlocking {
        // Given
        val repository = ProductoRepository()
        val personalizable = true

        // When
        val productos = repository.busquedaAvanzada(personalizable = personalizable)

        // Then
        assertTrue(productos.all { it.permitePersonalizacion == personalizable })
    }

    @Test
    fun busquedaAvanzada_conMultiplesFiltros_aplicaTodosLosFiltros() = runBlocking {
        // Given
        val repository = ProductoRepository()
        val categoria = "TC"
        val personalizable = true

        // When
        val productos = repository.busquedaAvanzada(
            categoria = categoria,
            personalizable = personalizable
        )

        // Then
        assertTrue(productos.all {
            it.categoria == categoria && it.permitePersonalizacion == personalizable
        })
    }

    @Test
    fun obtenerTodosLosProductos_retornaListaCompleta() = runBlocking {
        // Given
        val repository = ProductoRepository()

        // When
        val productos = repository.obtenerTodosLosProductos()

        // Then
        assertTrue(productos.isNotEmpty())
        assertTrue(productos.size >= 4)
    }
}

