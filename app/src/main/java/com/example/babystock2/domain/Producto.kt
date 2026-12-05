package com.example.babystock2.domain

import com.example.babystock2.data.entity.ProductoConCategoria
import com.example.babystock2.data.entity.ProductoEntity
import com.example.babystock2.data.entity.ProductoListItem
import com.example.babystock2.data.entity.UnidadMedida

data class Producto(
    val id: Int,
    val Nombre: String,
    val Descripcion: String?,
    val Cantidad: Int,
    val Unidad: UnidadMedida,
    val StockMinimo: Int,
    val Seguimiento: Boolean,
    val categoria: Categoria?
)

data class ProductoSinCate(
    val id: Int,
    val Nombre: String,
    val Descripcion: String?,
    val Cantidad: Int,
    val Unidad: UnidadMedida,
    val StockMinimo: Int,
    val Seguimiento: Boolean,
)


fun ProductoEntity.toDomain(): ProductoSinCate = ProductoSinCate(
    id = this.id,
    Nombre = this.Nombre,
    Descripcion = this.Descripcion,
    Cantidad = this.Cantidad,
    Unidad = this.Unidad,
    StockMinimo = this.StockMinimo,
    Seguimiento = this.Seguimiento,
)
fun ProductoConCategoria.toDomain(): Producto = Producto(
    id = this.producto.id,
    Nombre = this.producto.Nombre,
    Descripcion = this.producto.Descripcion,
    Cantidad = this.producto.Cantidad,
    Unidad = this.producto.Unidad,
    StockMinimo = this.producto.StockMinimo,
    Seguimiento = this.producto.Seguimiento,
    categoria = this.categoria.toDomain()
)

fun ProductoListItem.toDomain(): Producto = Producto(
    id = this.id,
    Nombre = this.Nombre,
    Descripcion = null,
    Cantidad = this.Cantidad,
    Unidad = this.Unidad,
    StockMinimo = this.StockMinimo,
    Seguimiento = this.Seguimiento,
    categoria = Categoria(
        id = this.CategoriaId,
        Nombre = "",
        ColorIcon = this.CategoriaColorIcon,
        Icon = this.categoriaIcon
    )
)

fun Producto.toEntity(categoriaId: Int? = null): ProductoEntity = ProductoEntity(
    id = this.id,
    CategoriaId = categoriaId ?: this.categoria?.id ?: 0,
    Nombre = this.Nombre,
    Descripcion = this.Descripcion,
    Cantidad = this.Cantidad,
    Unidad = this.Unidad,
    StockMinimo = this.StockMinimo,
    Seguimiento = this.Seguimiento,
)