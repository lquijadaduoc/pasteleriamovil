package com.example.panaderia

import com.example.panaderia.data.repository.CategoriaRepository
import org.junit.Test
import org.junit.Assert.*
import kotlinx.coroutines.runBlocking

/**
 * Pruebas unitarias para CategoriaRepository
 * Valida operaciones de obtención de categorías
 */
class CategoriaRepositoryTest {

    @Test
    fun obtenerTodasLasCategorias_retornaListaNoVacia() = runBlocking {
        // Given
        val repository = CategoriaRepository()

        // When
        val categorias = repository.obtenerTodasLasCategorias()

        // Then
        assertTrue(categorias.isNotEmpty())
        assertTrue(categorias.size >= 3)
    }

    @Test
    fun obtenerTodasLasCategorias_cadaCategoriaTieneIdYNombre() = runBlocking {
        // Given
        val repository = CategoriaRepository()

        // When
        val categorias = repository.obtenerTodasLasCategorias()

        // Then
        assertTrue(categorias.all { it.id.isNotEmpty() })
        assertTrue(categorias.all { it.nombre.isNotEmpty() })
    }

    @Test
    fun obtenerTodasLasCategorias_cadaCategoriaTieneIcono() = runBlocking {
        // Given
        val repository = CategoriaRepository()

        // When
        val categorias = repository.obtenerTodasLasCategorias()

        // Then
        assertTrue(categorias.all { it.icono.isNotEmpty() })
    }

    @Test
    fun obtenerTodasLasCategorias_categoriasUnicas() = runBlocking {
        // Given
        val repository = CategoriaRepository()

        // When
        val categorias = repository.obtenerTodasLasCategorias()
        val idsUnicos = categorias.map { it.id }.distinct()

        // Then
        assertEquals(categorias.size, idsUnicos.size)
    }

    @Test
    fun obtenerTodasLasCategorias_contieneCategoriasPrincipales() = runBlocking {
        // Given
        val repository = CategoriaRepository()

        // When
        val categorias = repository.obtenerTodasLasCategorias()
        val nombresCategoria = categorias.map { it.nombre }

        // Then
        assertTrue(
            nombresCategoria.any { it.contains("Pan", ignoreCase = true) } ||
            nombresCategoria.any { it.contains("Torta", ignoreCase = true) } ||
            nombresCategoria.any { it.contains("Pastel", ignoreCase = true) } ||
            nombresCategoria.any { it.contains("Galleta", ignoreCase = true) }
        )
    }
}

