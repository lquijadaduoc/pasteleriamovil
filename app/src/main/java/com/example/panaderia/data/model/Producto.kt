package com.example.panaderia.data.model

data class Producto(
    val id: Int,
    val codigo: String,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val imagenUrl: String,
    val tipo: TipoProducto,
    val categoria: String,
    val tamano: Tamano? = null,
    val forma: FormaProducto? = null,
    val permitePersonalizacion: Boolean = true
)

enum class TipoProducto {
    TORTA,
    PASTEL,
    GALLETA,
    POSTRE
}

enum class Tamano {
    PEQUENO,
    MEDIANO,
    GRANDE
}

enum class FormaProducto {
    CIRCULAR,
    CUADRADA,
    RECTANGULAR
}
