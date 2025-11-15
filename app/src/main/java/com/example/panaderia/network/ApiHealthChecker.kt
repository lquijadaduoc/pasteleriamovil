package com.example.panaderia.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

object ApiHealthChecker {
    private const val API_URL = "http://168.197.50.14:8080/api/"
    private const val TIMEOUT_MS = 5000

    suspend fun checkApiHealth(): ApiHealthStatus = withContext(Dispatchers.IO) {
        try {
            val url = URL("${API_URL}health")
            val connection = url.openConnection() as HttpURLConnection
            connection.connectTimeout = TIMEOUT_MS
            connection.readTimeout = TIMEOUT_MS
            connection.requestMethod = "GET"

            val responseCode = connection.responseCode
            connection.disconnect()

            when (responseCode) {
                200 -> ApiHealthStatus.HEALTHY
                else -> ApiHealthStatus.UNHEALTHY
            }
        } catch (e: java.net.SocketTimeoutException) {
            ApiHealthStatus.TIMEOUT
        } catch (e: Exception) {
            ApiHealthStatus.UNHEALTHY
        }
    }
}
