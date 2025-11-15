package com.example.panaderia.network

import java.io.IOException

/**
 * Excepción que envuelve errores de llamadas a la API.
 * - httpCode: código HTTP si aplica (p. ej. 400/401/500)
 * - errorBody: cuerpo de error textual si está disponible
 */
class ApiException(
    val httpCode: Int? = null,
    override val message: String? = null,
    val errorBody: String? = null,
    cause: Throwable? = null
) : IOException(message, cause)

