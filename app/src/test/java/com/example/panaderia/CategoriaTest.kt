package com.example.panaderia

import com.example.panaderia.data.model.Categoria
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para el modelo Categoria
 * Valida la estructura y propiedades de las categorías
 */
class CategoriaTest {

    @Test
    fun crearCategoria_conDatosValidos_retornaCategoriaCompleta() {
        // Given
        val id = "TC"
        val nombre = "Pasteles"
        val descripcion = "Pasteles y tortas"
        val icono = "🎂"

        // When
        val categoria = Categoria(
            id = id,
            nombre = nombre,
            descripcion = descripcion,
            icono = icono
        )

        // Then
        assertEquals(id, categoria.id)
        assertEquals(nombre, categoria.nombre)
        assertEquals(descripcion, categoria.descripcion)
        assertEquals(icono, categoria.icono)
    }

    @Test
    fun categoria_conIcono_retornaIconoAsignado() {
        // Given
        val categoria = Categoria(
            id = "PT",
            nombre = "Panes",
            descripcion = "Panes tradicionales",
            icono = "🥖"
        )

        // When
        val icono = categoria.icono

        // Then
        assertEquals("🥖", icono)
    }

    @Test
    fun categoria_comparacion_porId() {
        // Given
        val categoria1 = Categoria(id = "TC", nombre = "Pasteles", descripcion = "Tortas", icono = "🎂")
        val categoria2 = Categoria(id = "TC", nombre = "Pasteles", descripcion = "Tortas", icono = "🎂")
        val categoria3 = Categoria(id = "PT", nombre = "Panes", descripcion = "Panes", icono = "🥖")

        // When & Then
        assertEquals(categoria1.id, categoria2.id)
        assertNotEquals(categoria1.id, categoria3.id)
    }

    @Test
    fun categorias_listar_ordenaPorNombre() {
        // Given
        val categorias = mutableListOf(
            Categoria(id = "G", nombre = "Galletas", descripcion = "Galletas", icono = "🍪"),
            Categoria(id = "P", nombre = "Pasteles", descripcion = "Pasteles", icono = "🎂"),
            Categoria(id = "PA", nombre = "Panes", descripcion = "Panes", icono = "🥖")
        )

        // When
        val categoriasOrdenadas = categorias.sortedBy { it.nombre }

        // Then
        assertEquals("Galletas", categoriasOrdenadas[0].nombre)
        assertEquals("Panes", categoriasOrdenadas[1].nombre)
        assertEquals("Pasteles", categoriasOrdenadas[2].nombre)
    }

    @Test
    fun categoria_filtrarPorNombre_encuentraCoincidencias() {
        // Given
        val categorias = listOf(
            Categoria(id = "P", nombre = "Pasteles", descripcion = "Pasteles", icono = "🎂"),
            Categoria(id = "PA", nombre = "Panes", descripcion = "Panes", icono = "🥖"),
            Categoria(id = "PQ", nombre = "Panqueques", descripcion = "Panqueques", icono = "🥞")
        )
        val busqueda = "Pan"

        // When
        val resultados = categorias.filter {
            it.nombre.contains(busqueda, ignoreCase = true)
        }

        // Then
        assertEquals(2, resultados.size)
        assertTrue(resultados.any { it.nombre == "Panes" })
        assertTrue(resultados.any { it.nombre == "Panqueques" })
    }
}

