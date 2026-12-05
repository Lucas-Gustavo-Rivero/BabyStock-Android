package com.example.babystock2.data.entity

data class ProductoListItem(
    val id: Int,
    val Nombre: String,
    val Cantidad: Int,
    val Unidad: UnidadMedida,
    val StockMinimo: Int,
    val Seguimiento: Boolean,
    val CategoriaId: Int,
    val CategoriaColorIcon: String,
    val categoriaIcon: String,
)
