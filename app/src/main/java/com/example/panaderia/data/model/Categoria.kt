package com.example.panaderia.data.model

data class Categoria(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val icono: String
)

enum class CategoriaType(val displayName: String, val id: String) {
    TORTAS_CUADRADAS("Tortas Cuadradas", "TC"),
    TORTAS_CIRCULARES("Tortas Circulares", "TT"),
    POSTRES_INDIVIDUALES("Postres Individuales", "PI"),
    PRODUCTOS_SIN_AZUCAR("Productos Sin Azúcar", "PSA"),
    PASTELERIA_TRADICIONAL("Pastelería Tradicional", "PT"),
    PRODUCTOS_SIN_GLUTEN("Productos Sin Gluten", "PG"),
    PRODUCTOS_VEGANA("Productos Vegana", "PV"),
    TORTAS_ESPECIALES("Tortas Especiales", "TE")
}

