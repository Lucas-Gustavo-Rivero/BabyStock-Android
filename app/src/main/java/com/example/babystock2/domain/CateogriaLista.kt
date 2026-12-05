package com.example.babystock2.domain

import com.example.babystock2.data.entity.CategoriaConConteo
import com.example.babystock2.data.entity.CategoriaConProductos

data class CateogriaLista(
    val id: Int,
    val Nombre: String,
    val ColorIcon: String,
    val Icon: String,
    val CantidadProducto: Int
)


data class CategoriaDetail(
    val categoria: Categoria,
    val productos: List<ProductoSinCate>
)

fun CategoriaConConteo.toDomain(): CateogriaLista = CateogriaLista(
    id = this.id,
    Nombre = this.Nombre,
    ColorIcon = this.ColorIcon,
    Icon = this.Icon,
    CantidadProducto = this.cantidad
)

fun CategoriaConProductos.toDomain(): CategoriaDetail = CategoriaDetail(
    categoria = this.categoria.toDomain(),
    productos = this.productos.map { it.toDomain() }
)