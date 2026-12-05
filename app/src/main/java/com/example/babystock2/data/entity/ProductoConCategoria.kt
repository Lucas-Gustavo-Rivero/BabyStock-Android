package com.example.babystock2.data.entity

import androidx.room.Embedded
import androidx.room.Relation

data class ProductoConCategoria(
    @Embedded val producto: ProductoEntity,

    @Relation(
        parentColumn = "CategoriaId",
        entityColumn = "id"
    )

    val categoria: CategoriaEntity
)
