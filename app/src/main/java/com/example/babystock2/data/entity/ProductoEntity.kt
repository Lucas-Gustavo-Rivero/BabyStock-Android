package com.example.babystock2.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

enum class UnidadMedida{
    UNIDAD, PAQUETE, ENVASE
}

@Entity(
    tableName = "Productos",
    foreignKeys = [
        ForeignKey(
            entity = CategoriaEntity::class,
            parentColumns = ["id"],
            childColumns = ["CategoriaId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class ProductoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(name = "CategoriaId")
    val CategoriaId: Int,
    val Nombre: String,
    val Descripcion: String?,
    val Cantidad: Int,
    val Unidad : UnidadMedida,
    val StockMinimo: Int,
    val Seguimiento: Boolean,
)
