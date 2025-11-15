package com.example.panaderia.network

import com.example.panaderia.data.model.PedidoData
import com.google.gson.*
import java.lang.reflect.Type

/**
 * Deserializador para lista de pedidos que puede venir como array directo o envuelto en objeto
 */
class PedidosListDeserializer : JsonDeserializer<List<PedidoData>> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): List<PedidoData> {
        if (json == null || json.isJsonNull) {
            return emptyList()
        }

        return try {
            // Crear un Gson sin el deserializador personalizado para evitar recursión
            val gson = Gson()
            val pedidoListType = object : com.google.gson.reflect.TypeToken<List<PedidoData>>() {}.type

            when {
                // Caso 1: Array directo [...]
                json.isJsonArray -> {
                    gson.fromJson(json, pedidoListType)
                }
                // Caso 2: Objeto envuelto {"success": true, "pedidos": [...]}
                json.isJsonObject -> {
                    val obj = json.asJsonObject
                    if (obj.has("pedidos")) {
                        val pedidosArray = obj.get("pedidos")
                        if (pedidosArray != null && pedidosArray.isJsonArray) {
                            gson.fromJson(pedidosArray, pedidoListType)
                        } else {
                            emptyList()
                        }
                    } else {
                        emptyList()
                    }
                }
                else -> emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
