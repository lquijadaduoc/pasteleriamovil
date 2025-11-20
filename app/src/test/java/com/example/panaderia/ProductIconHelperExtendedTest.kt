package com.example.panaderia

import com.example.panaderia.utils.ProductIconHelper
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas adicionales para ProductIconHelper
 * Valida la asignación de iconos para diferentes categorías
 */
class ProductIconHelperExtendedTest {

    @Test
    fun getIconForProduct_cupcake_retornaIconoCorrecto() {
        // Given
        val producto = "Cupcake de Vainilla"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🧁", icono)
    }

    @Test
    fun getIconForProduct_empanada_retornaIconoCorrecto() {
        // Given
        val producto = "Empanada de Queso"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🥟", icono)
    }

    @Test
    fun getIconForProduct_brownie_retornaIconoCorrecto() {
        // Given
        val producto = "Brownie de Chocolate"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🟫", icono)
    }

    @Test
    fun getIconForProduct_macaron_retornaIconoCorrecto() {
        // Given
        val producto = "Macaron Francés"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🎨", icono)
    }

    @Test
    fun getIconForProduct_caracteristicasEspeciales_vegano() {
        // Given
        val producto = "Pastel Vegano"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🌱", icono)
    }

    @Test
    fun getIconForProduct_caracteristicasEspeciales_sinGluten() {
        // Given
        val producto = "Pan sin Gluten"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🌾", icono)
    }

    @Test
    fun getIconForProduct_ocasionEspecial_cumpleanos() {
        // Given
        val producto = "Torta de Cumpleaños"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        assertEquals("🎉", icono)
    }

    @Test
    fun getIconForProduct_multiplesPalabras_priorizaCorrectamente() {
        // Given
        val producto = "Pan de Chocolate con Croissant"

        // When
        val icono = ProductIconHelper.getIconForProduct(producto)

        // Then
        // Chocolate tiene prioridad sobre pan
        assertEquals("🍫", icono)
    }

    @Test
    fun getIconsForProduct_conDescripcion_retornaMultiplesIconos() {
        // Given
        val producto = "Pastel"
        val descripcion = "Vegano y sin gluten"

        // When
        val iconos = ProductIconHelper.getIconsForProduct(producto, descripcion)

        // Then
        assertNotNull(iconos)
        assertTrue(iconos.contains("🌱"))
        assertTrue(iconos.contains("🌾"))
    }

    @Test
    fun getColorForProduct_chocolate_retornaColorMarron() {
        // Given
        val producto = "Torta de Chocolate"

        // When
        val color = ProductIconHelper.getColorForProduct(producto)

        // Then
        assertEquals(0xFF8B4513, color)
    }
}

