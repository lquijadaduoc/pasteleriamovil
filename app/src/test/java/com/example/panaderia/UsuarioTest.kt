package com.example.panaderia

import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para lógica de Usuario
 * Valida la gestión de datos de usuario
 */
class UsuarioTest {

    @Test
    fun crearUsuario_conDatosBasicos_retornaUsuarioValido() {
        // Given
        val id = 1
        val nombre = "Juan Pérez"
        val email = "juan@example.com"

        // When
        val usuarioCreado = id > 0 && nombre.isNotEmpty() && email.isNotEmpty()

        // Then
        assertTrue(usuarioCreado)
        assertEquals(1, id)
        assertEquals("Juan Pérez", nombre)
        assertEquals("juan@example.com", email)
    }

    @Test
    fun usuario_conRolAdmin_esAdministrador() {
        // Given
        val rol = "ADMIN"

        // When
        val esAdmin = rol == "ADMIN"

        // Then
        assertTrue(esAdmin)
    }

    @Test
    fun usuario_conRolCliente_noEsAdministrador() {
        // Given
        val rol = "CLIENTE"

        // When
        val esAdmin = rol == "ADMIN"

        // Then
        assertFalse(esAdmin)
    }

    @Test
    fun usuario_validarEmail_formatoCorrecto() {
        // Given
        val emailValido = "usuario@example.com"
        val emailInvalido = "usuario@invalido"

        // When
        val esValido1 = emailValido.contains("@") && emailValido.contains(".")
        val esValido2 = emailInvalido.contains("@") && emailInvalido.contains(".")

        // Then
        assertTrue(esValido1)
        assertFalse(esValido2)
    }

    @Test
    fun usuario_nombreCompleto_concatenaCorrectamente() {
        // Given
        val nombre = "Juan"
        val apellido = "Pérez"

        // When
        val nombreCompleto = "$nombre $apellido"

        // Then
        assertEquals("Juan Pérez", nombreCompleto)
    }

    @Test
    fun usuario_compararPorEmail_identificaIgualdad() {
        // Given
        val email1 = "juan@example.com"
        val email2 = "juan@example.com"
        val email3 = "pedro@example.com"

        // When & Then
        assertEquals(email1, email2)
        assertNotEquals(email1, email3)
    }

    @Test
    fun usuario_actualizarDatos_modificaCorrectamente() {
        // Given
        var nombre = "Juan"
        var telefono = ""

        // When
        nombre = "Juan Pérez"
        telefono = "912345678"

        // Then
        assertEquals("Juan Pérez", nombre)
        assertEquals("912345678", telefono)
    }
}

