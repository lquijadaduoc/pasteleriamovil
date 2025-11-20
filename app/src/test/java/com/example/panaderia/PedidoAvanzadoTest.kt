package com.example.panaderia

import com.example.panaderia.data.model.PedidoData
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias ampliadas para el modelo Pedido
 * Valida estados, cálculos y transformaciones
 */
class PedidoAvanzadoTest {

    @Test
    fun filtrarPedidos_porEstado_retornaSoloCoincidencias() {
        // Given
        val pedidos = listOf(
            PedidoData(id = 1, total = 10.0, estado = "PENDIENTE", numeroPedido = "P001"),
            PedidoData(id = 2, total = 20.0, estado = "ENTREGADO", numeroPedido = "P002"),
            PedidoData(id = 3, total = 30.0, estado = "PENDIENTE", numeroPedido = "P003")
        )

        // When
        val pedidosPendientes = pedidos.filter { it.estado == "PENDIENTE" }

        // Then
        assertEquals(2, pedidosPendientes.size)
        assertTrue(pedidosPendientes.all { it.estado == "PENDIENTE" })
    }

    @Test
    fun calcularTotalPedidos_sumaCorrectamente() {
        // Given
        val pedidos = listOf(
            PedidoData(id = 1, total = 10.0, estado = "ENTREGADO", numeroPedido = "P001"),
            PedidoData(id = 2, total = 20.0, estado = "ENTREGADO", numeroPedido = "P002"),
            PedidoData(id = 3, total = 30.0, estado = "ENTREGADO", numeroPedido = "P003")
        )

        // When
        val totalGeneral = pedidos.sumOf { it.total }

        // Then
        assertEquals(60.0, totalGeneral, 0.01)
    }

    @Test
    fun agruparPedidos_porEstado_agrupCorrectamente() {
        // Given
        val pedidos = listOf(
            PedidoData(id = 1, total = 10.0, estado = "PENDIENTE", numeroPedido = "P001"),
            PedidoData(id = 2, total = 20.0, estado = "ENTREGADO", numeroPedido = "P002"),
            PedidoData(id = 3, total = 30.0, estado = "PENDIENTE", numeroPedido = "P003")
        )

        // When
        val pedidosAgrupados = pedidos.groupBy { it.estado }

        // Then
        assertEquals(2, pedidosAgrupados.keys.size)
        assertEquals(2, pedidosAgrupados["PENDIENTE"]?.size)
        assertEquals(1, pedidosAgrupados["ENTREGADO"]?.size)
    }

    @Test
    fun ordenarPedidos_porNumero_ordenaCorrectamente() {
        // Given
        val pedidos = listOf(
            PedidoData(id = 3, total = 10.0, estado = "PENDIENTE", numeroPedido = "P003"),
            PedidoData(id = 1, total = 20.0, estado = "ENTREGADO", numeroPedido = "P001"),
            PedidoData(id = 2, total = 30.0, estado = "PENDIENTE", numeroPedido = "P002")
        )

        // When
        val pedidosOrdenados = pedidos.sortedBy { it.numeroPedido }

        // Then
        assertEquals("P001", pedidosOrdenados[0].numeroPedido)
        assertEquals("P002", pedidosOrdenados[1].numeroPedido)
        assertEquals("P003", pedidosOrdenados[2].numeroPedido)
    }

    @Test
    fun calcularPromedioPedido_retornaPromedioCorrect() {
        // Given
        val pedidos = listOf(
            PedidoData(id = 1, total = 10.0, estado = "ENTREGADO", numeroPedido = "P001"),
            PedidoData(id = 2, total = 20.0, estado = "ENTREGADO", numeroPedido = "P002"),
            PedidoData(id = 3, total = 30.0, estado = "ENTREGADO", numeroPedido = "P003")
        )

        // When
        val promedio = pedidos.sumOf { it.total } / pedidos.size

        // Then
        assertEquals(20.0, promedio, 0.01)
    }

    @Test
    fun validarEstados_todosLosEstadosDisponibles() {
        // Given
        val estados = listOf(
            "PENDIENTE",
            "EN_PREPARACION",
            "LISTO",
            "ENTREGADO",
            "CANCELADO"
        )

        // Then
        assertEquals(5, estados.size)
        assertTrue(estados.contains("PENDIENTE"))
        assertTrue(estados.contains("ENTREGADO"))
    }

    @Test
    fun contarPedidosPorEstado_cuentaCorrectamente() {
        // Given
        val pedidos = listOf(
            PedidoData(id = 1, total = 10.0, estado = "PENDIENTE", numeroPedido = "P001"),
            PedidoData(id = 2, total = 20.0, estado = "PENDIENTE", numeroPedido = "P002"),
            PedidoData(id = 3, total = 30.0, estado = "ENTREGADO", numeroPedido = "P003")
        )

        // When
        val pedidosPendientes = pedidos.count { it.estado == "PENDIENTE" }
        val pedidosEntregados = pedidos.count { it.estado == "ENTREGADO" }

        // Then
        assertEquals(2, pedidosPendientes)
        assertEquals(1, pedidosEntregados)
    }
}

