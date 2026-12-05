package com.example.babystock2.domain

import com.example.babystock2.data.entity.CategoriaEntity

data class Categoria(
    val id: Int,
    val Nombre: String,
    val ColorIcon: String,
    val Icon: String
)

fun Categoria.toEntity(): CategoriaEntity = CategoriaEntity(
    id = id,
    Nombre = Nombre,
    ColorIcon = ColorIcon,
    Icon = Icon
)

fun CategoriaEntity.toDomain(): Categoria = Categoria(
    id = id,
    Nombre = Nombre,
    ColorIcon = ColorIcon,
    Icon = Icon
)
