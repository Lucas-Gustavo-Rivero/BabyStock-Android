package com.example.babystock2.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.babystock2.data.entity.ProductoConCategoria
import com.example.babystock2.data.entity.ProductoEntity
import com.example.babystock2.data.entity.ProductoListItem
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducto(producto: ProductoEntity)

    @Update
    suspend fun updateProducto(producto: ProductoEntity)

    @Delete
    suspend fun deleteProducto(producto: ProductoEntity)

    @Transaction
    @Query("SELECT * FROM Productos WHERE id = :productoId")
    suspend fun getProductoConCategoriaPorId(productoId: Int): ProductoConCategoria?

    @Query("""
        SELECT
            p.id, p.Nombre, p.Cantidad, p.Unidad, p.StockMinimo, p.Seguimiento,
            c.id AS CategoriaId,
            c.ColorIcon AS CategoriaColorIcon,
            c.Icon AS categoriaIcon
            FROM Productos p
            INNER JOIN Categorias c ON p.CategoriaId = c.id
    """)
    fun getProductosConCategoria(): Flow<List<ProductoListItem>>


}