package com.example.panaderia.network

import com.example.panaderia.data.model.VentaData
import com.google.gson.*
import java.lang.reflect.Type

/**
 * Deserializador para lista de ventas que puede venir como array directo o envuelto en objeto
 */
class VentasListDeserializer : JsonDeserializer<List<VentaData>> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): List<VentaData> {
        if (json == null || json.isJsonNull) {
            return emptyList()
        }

        return try {
            // Crear un Gson sin el deserializador personalizado para evitar recursión
            val gson = Gson()
            val ventaListType = object : com.google.gson.reflect.TypeToken<List<VentaData>>() {}.type

            when {
                // Caso 1: Array directo [...]
                json.isJsonArray -> {
                    gson.fromJson(json, ventaListType)
                }
                // Caso 2: Objeto envuelto {"success": true, "ventas": [...]}
                json.isJsonObject -> {
                    val obj = json.asJsonObject
                    if (obj.has("ventas")) {
                        val ventasArray = obj.get("ventas")
                        if (ventasArray != null && ventasArray.isJsonArray) {
                            gson.fromJson(ventasArray, ventaListType)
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
