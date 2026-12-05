package com.example.babystock2.data.entity

import androidx.room.Embedded
import androidx.room.Relation

data class CategoriaConProductos(
    @Embedded val categoria: CategoriaEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "CategoriaId"
    )
    val productos: List<ProductoEntity>
)
