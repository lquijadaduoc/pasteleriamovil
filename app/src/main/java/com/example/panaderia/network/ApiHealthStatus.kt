package com.example.panaderia.network

enum class ApiHealthStatus {
    HEALTHY,
    UNHEALTHY,
    TIMEOUT,
    UNKNOWN;

    fun isHealthy(): Boolean = this == HEALTHY

    fun getMessage(): String = when (this) {
        HEALTHY -> "API funcionando correctamente"
        UNHEALTHY -> "API no disponible - usando datos locales"
        TIMEOUT -> "Tiempo de espera agotado - usando datos locales"
        UNKNOWN -> "Estado de API desconocido"
    }
}
