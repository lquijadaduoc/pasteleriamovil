package com.example.panaderia.data.model

import com.google.gson.annotations.SerializedName

data class Producto(
    val id: Int = 0,
    val codigo: String = "",
    val nombre: String = "",
    val descripcion: String? = null,
    val precio: Double? = null,

    // Soporte para ambos nombres de campo de imagen
    @SerializedName("imagen")
    val imagen: String? = null,
    @SerializedName("imagenUrl")
    val imagenUrl: String? = null,

    val stock: Int? = null,

    // Mapeo correcto de tipo/tipoProducto
    @SerializedName("tipo")
    val tipo: TipoProducto? = null,
    @SerializedName("tipoProducto")
    val tipoProducto: TipoProducto? = null,

    val categoria: String? = null,

    // Mapeo de tamaño con snake_case
    @SerializedName("tamano")
    val tamano: Tamano? = null,
    @SerializedName("tamaño")
    val tamanoAlt: Tamano? = null,

    val forma: FormaProducto? = null,

    // Mapeo de personalización
    @SerializedName("permitePersonalizacion")
    val permitePersonalizacion: Boolean? = true,
    @SerializedName("personalizable")
    val personalizable: Boolean? = null,

    // Campos adicionales de la API
    @SerializedName("sinAzucar")
    val sinAzucar: Boolean? = null,
    @SerializedName("sinGluten")
    val sinGluten: Boolean? = null,
    val vegano: Boolean? = null
)

enum class TipoProducto {
    TORTA,
    PASTEL,
    GALLETA,
    POSTRE
}

enum class Tamano {
    @SerializedName("PEQUENO")
    PEQUENO,
    @SerializedName("PEQUEÑO")
    PEQUEÑO,
    MEDIANO,
    GRANDE
}

enum class FormaProducto {
    CIRCULAR,
    CUADRADA,
    RECTANGULAR
}
