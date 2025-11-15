package com.example.panaderia.network

import com.example.panaderia.data.model.PedidoData
import com.example.panaderia.data.model.PedidosUsuarioResponse
import com.google.gson.*
import java.lang.reflect.Type

/**
 * Deserializador personalizado para manejar la respuesta de pedidos de usuario
 * que puede ser un array directo o un objeto con mensaje de error
 */
class PedidosUsuarioDeserializer : JsonDeserializer<PedidosUsuarioResponse> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): PedidosUsuarioResponse {
        if (json == null || json.isJsonNull) {
            return PedidosUsuarioResponse(pedidos = emptyList())
        }

        return try {
            // Crear un Gson sin el deserializador personalizado para evitar recursión
            val gson = Gson()
            val pedidoListType = object : com.google.gson.reflect.TypeToken<List<PedidoData>>() {}.type

            when {
                // Si es un array, parsear directamente los pedidos
                json.isJsonArray -> {
                    val pedidos = gson.fromJson<List<PedidoData>>(json, pedidoListType)
                    PedidosUsuarioResponse(pedidos = pedidos)
                }
                // Si es un objeto, intentar extraer los pedidos o el mensaje de error
                json.isJsonObject -> {
                    val obj = json.asJsonObject

                    // Caso 1: {"success": true/false, "pedidos": [...]}
                    if (obj.has("pedidos")) {
                        val pedidosArray = obj.get("pedidos")
                        val pedidos = if (pedidosArray != null && pedidosArray.isJsonArray) {
                            gson.fromJson<List<PedidoData>>(pedidosArray, pedidoListType)
                        } else {
                            emptyList()
                        }
                        PedidosUsuarioResponse(pedidos = pedidos)
                    }
                    // Caso 2: Mensaje de error {"message": "...", "error": "..."}
                    else {
                        val message = obj.get("message")?.asString
                        val error = obj.get("error")?.asString
                        PedidosUsuarioResponse(
                            pedidos = emptyList(),
                            message = message,
                            error = error
                        )
                    }
                }
                else -> {
                    PedidosUsuarioResponse(
                        pedidos = emptyList(),
                        error = "Formato de respuesta inesperado"
                    )
                }
            }
        } catch (e: Exception) {
            // Si falla el parseo, devolver lista vacía con el error
            PedidosUsuarioResponse(
                pedidos = emptyList(),
                error = "Error al procesar respuesta: ${e.message}"
            )
        }
    }
}
