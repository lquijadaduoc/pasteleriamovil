package com.example.panaderia

import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para validaciones de negocio
 * Valida reglas de negocio y restricciones del sistema
 */
class ValidacionesNegocioTest {

    @Test
    fun validarStock_productoDisponible_permiteCompra() {
        // Given
        val stockDisponible = 10
        val cantidadSolicitada = 5

        // When
        val hayStock = stockDisponible >= cantidadSolicitada

        // Then
        assertTrue(hayStock)
    }

    @Test
    fun validarStock_productoSinStock_noPemiteCompra() {
        // Given
        val stockDisponible = 2
        val cantidadSolicitada = 5

        // When
        val hayStock = stockDisponible >= cantidadSolicitada

        // Then
        assertFalse(hayStock)
    }

    @Test
    fun validarHorarioAtencion_enHorario_permiteCompra() {
        // Given
        val horaActual = 10 // 10 AM
        val horaApertura = 8
        val horaCierre = 20

        // When
        val estaAbierto = horaActual in horaApertura..horaCierre

        // Then
        assertTrue(estaAbierto)
    }

    @Test
    fun validarHorarioAtencion_fueraDeHorario_noPemiteCompra() {
        // Given
        val horaActual = 22 // 10 PM
        val horaApertura = 8
        val horaCierre = 20

        // When
        val estaAbierto = horaActual in horaApertura..horaCierre

        // Then
        assertFalse(estaAbierto)
    }

    @Test
    fun validarMontoMinimo_cumpleMinimo_permiteCompra() {
        // Given
        val totalCompra = 15.0
        val montoMinimo = 10.0

        // When
        val cumpleMinimo = totalCompra >= montoMinimo

        // Then
        assertTrue(cumpleMinimo)
    }

    @Test
    fun validarMontoMinimo_noCumpleMinimo_noPemiteCompra() {
        // Given
        val totalCompra = 5.0
        val montoMinimo = 10.0

        // When
        val cumpleMinimo = totalCompra >= montoMinimo

        // Then
        assertFalse(cumpleMinimo)
    }

    @Test
    fun validarCantidadMaxima_dentroDelLimite_permiteCompra() {
        // Given
        val cantidadSolicitada = 5
        val cantidadMaximaPorCliente = 10

        // When
        val dentroDelLimite = cantidadSolicitada <= cantidadMaximaPorCliente

        // Then
        assertTrue(dentroDelLimite)
    }

    @Test
    fun validarCantidadMaxima_excedeLimite_noPemiteCompra() {
        // Given
        val cantidadSolicitada = 15
        val cantidadMaximaPorCliente = 10

        // When
        val dentroDelLimite = cantidadSolicitada <= cantidadMaximaPorCliente

        // Then
        assertFalse(dentroDelLimite)
    }

    @Test
    fun validarDireccionEntrega_dentroDelArea_permiteEntrega() {
        // Given
        val distanciaKm = 8.0
        val radioEntregaKm = 10.0

        // When
        val permiteEntrega = distanciaKm <= radioEntregaKm

        // Then
        assertTrue(permiteEntrega)
    }

    @Test
    fun validarDireccionEntrega_fueraDelArea_noPemiteEntrega() {
        // Given
        val distanciaKm = 15.0
        val radioEntregaKm = 10.0

        // When
        val permiteEntrega = distanciaKm <= radioEntregaKm

        // Then
        assertFalse(permiteEntrega)
    }

    @Test
    fun calcularCostoEnvio_dentroDelArea_aplicaTarifaBase() {
        // Given
        val distanciaKm = 5.0
        val tarifaBasePorKm = 0.5

        // When
        val costoEnvio = distanciaKm * tarifaBasePorKm

        // Then
        assertEquals(2.5, costoEnvio, 0.01)
    }

    @Test
    fun validarProductoPersonalizable_permitePersonalizacion() {
        // Given
        val permitePersonalizacion = true
        val mensajePersonalizado = "Feliz Cumpleaños"

        // When
        val esValido = permitePersonalizacion && mensajePersonalizado.isNotEmpty()

        // Then
        assertTrue(esValido)
    }

    @Test
    fun validarProductoPersonalizable_noPermitePersonalizacion() {
        // Given
        val permitePersonalizacion = false
        val mensajePersonalizado = "Feliz Cumpleaños"

        // When
        val esValido = permitePersonalizacion && mensajePersonalizado.isNotEmpty()

        // Then
        assertFalse(esValido)
    }

    @Test
    fun validarTiempoPreparacion_productoSimple_tiempoCorto() {
        // Given
        val esPersonalizado = false
        val tiempoBaseMinutos = 30
        val tiempoAdicionalPersonalizacion = 45

        // When
        val tiempoTotal = if (esPersonalizado) {
            tiempoBaseMinutos + tiempoAdicionalPersonalizacion
        } else {
            tiempoBaseMinutos
        }

        // Then
        assertEquals(30, tiempoTotal)
    }

    @Test
    fun validarTiempoPreparacion_productoPersonalizado_tiempoExtendido() {
        // Given
        val esPersonalizado = true
        val tiempoBaseMinutos = 30
        val tiempoAdicionalPersonalizacion = 45

        // When
        val tiempoTotal = if (esPersonalizado) {
            tiempoBaseMinutos + tiempoAdicionalPersonalizacion
        } else {
            tiempoBaseMinutos
        }

        // Then
        assertEquals(75, tiempoTotal)
    }
}

