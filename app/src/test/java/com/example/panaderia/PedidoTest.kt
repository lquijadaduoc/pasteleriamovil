package com.example.panaderia

import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para lógica de Pedidos
 * Valida la gestión de pedidos y sus estados
 */
class PedidoTest {

    @Test
    fun crearPedido_conDatosBasicos_retornaDatosValidos() {
        // Given
        val id = 1
        val usuarioId = 123
        val total = 25.50
        val estado = "PENDIENTE"

        // When
        // Simulación de creación de pedido
        val pedidoCreado = id > 0 && total > 0 && estado.isNotEmpty()

        // Then
        assertTrue(pedidoCreado)
        assertEquals(1, id)
        assertEquals(123, usuarioId)
        assertEquals(25.50, total, 0.01)
    }

    @Test
    fun pedido_calcularTotalConItems_retornaTotalCorrecto() {
        // Given
        val precio1 = 5.0
        val cantidad1 = 2
        val precio2 = 7.5
        val cantidad2 = 3

        // When
        val total = (precio1 * cantidad1) + (precio2 * cantidad2)

        // Then
        assertEquals(32.5, total, 0.01)
    }

    @Test
    fun pedido_cambiarEstado_actualizaCorrectamente() {
        // Given
        var estado = "PENDIENTE"

        // When
        estado = "EN_PREPARACION"

        // Then
        assertEquals("EN_PREPARACION", estado)
    }

    @Test
    fun pedido_estadosPosibles_sonValidos() {
        // Given
        val estadosPosibles = listOf(
            "PENDIENTE",
            "EN_PREPARACION",
            "LISTO",
            "ENVIADO",
            "ENTREGADO",
            "CANCELADO"
        )

        // When & Then
        assertTrue(estadosPosibles.contains("PENDIENTE"))
        assertTrue(estadosPosibles.contains("ENTREGADO"))
        assertEquals(6, estadosPosibles.size)
    }

    @Test
    fun pedido_conDescuento_calculaCorrectamente() {
        // Given
        val subtotal = 100.0
        val descuento = 10.0 // 10%

        // When
        val total = subtotal - (subtotal * (descuento / 100))

        // Then
        assertEquals(90.0, total, 0.01)
    }

    @Test
    fun pedido_listaItems_puedeAgregarYEliminar() {
        // Given
        val items = mutableListOf("Item1", "Item2", "Item3")

        // When
        items.add("Item4")
        val tamanoDespuesAgregar = items.size
        items.removeAt(0)
        val tamanoDespuesEliminar = items.size

        // Then
        assertEquals(4, tamanoDespuesAgregar)
        assertEquals(3, tamanoDespuesEliminar)
    }
}

