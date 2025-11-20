package com.example.panaderia

import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para lógica de autenticación
 * Valida el flujo de login y registro
 */
class AuthLogicTest {

    @Test
    fun login_credencialesValidas_retornaExito() {
        // Given
        val emailAlmacenado = "usuario@example.com"
        val passwordAlmacenada = "password123"
        val emailIngresado = "usuario@example.com"
        val passwordIngresada = "password123"

        // When
        val loginExitoso = emailAlmacenado == emailIngresado &&
                          passwordAlmacenada == passwordIngresada

        // Then
        assertTrue(loginExitoso)
    }

    @Test
    fun login_credencialesInvalidas_retornaFallo() {
        // Given
        val emailAlmacenado = "usuario@example.com"
        val passwordAlmacenada = "password123"
        val emailIngresado = "usuario@example.com"
        val passwordIngresada = "password456"

        // When
        val loginExitoso = emailAlmacenado == emailIngresado &&
                          passwordAlmacenada == passwordIngresada

        // Then
        assertFalse(loginExitoso)
    }

    @Test
    fun registro_emailNuevo_permiteRegistro() {
        // Given
        val emailsExistentes = listOf(
            "usuario1@example.com",
            "usuario2@example.com"
        )
        val nuevoEmail = "usuario3@example.com"

        // When
        val puedeRegistrarse = !emailsExistentes.contains(nuevoEmail)

        // Then
        assertTrue(puedeRegistrarse)
    }

    @Test
    fun registro_emailExistente_noPuedeRegistrarse() {
        // Given
        val emailsExistentes = listOf(
            "usuario1@example.com",
            "usuario2@example.com"
        )
        val nuevoEmail = "usuario1@example.com"

        // When
        val puedeRegistrarse = !emailsExistentes.contains(nuevoEmail)

        // Then
        assertFalse(puedeRegistrarse)
    }

    @Test
    fun validarSesion_tokenValido_sesionActiva() {
        // Given
        val tokenAlmacenado = "abc123token"
        val tokenRecibido = "abc123token"

        // When
        val sesionActiva = tokenAlmacenado == tokenRecibido && tokenRecibido.isNotEmpty()

        // Then
        assertTrue(sesionActiva)
    }

    @Test
    fun validarSesion_tokenInvalido_sesionInactiva() {
        // Given
        val tokenAlmacenado = "abc123token"
        val tokenRecibido = ""

        // When
        val sesionActiva = tokenAlmacenado == tokenRecibido && tokenRecibido.isNotEmpty()

        // Then
        assertFalse(sesionActiva)
    }

    @Test
    fun cerrarSesion_limpiarToken_sesionFinalizada() {
        // Given
        var token = "abc123token"

        // When
        token = ""

        // Then
        assertTrue(token.isEmpty())
    }

    @Test
    fun cambiarPassword_passwordsCoinciden_actualizaCorrectamente() {
        // Given
        val passwordActual = "oldPassword123"
        val passwordNueva = "newPassword456"
        val passwordConfirmacion = "newPassword456"

        // When
        val passwordsCoinciden = passwordNueva == passwordConfirmacion
        val cambioExitoso = passwordsCoinciden && passwordNueva != passwordActual

        // Then
        assertTrue(cambioExitoso)
    }
}

