package com.example.babystock2.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Categorias")
data class CategoriaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val Nombre: String,
    val ColorIcon: String,
    val Icon: String
)