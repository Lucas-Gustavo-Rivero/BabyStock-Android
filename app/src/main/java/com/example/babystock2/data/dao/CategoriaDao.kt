package com.example.babystock2.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.babystock2.data.entity.CategoriaConConteo
import com.example.babystock2.data.entity.CategoriaConProductos
import com.example.babystock2.data.entity.CategoriaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoriaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(Categoria: CategoriaEntity)

    @Update
    suspend fun update(Categoria: CategoriaEntity)

    @Delete
    suspend fun delete(Categoria: CategoriaEntity)

    @Query("SELECT * FROM Categorias")
    fun getCategorias(): Flow<List<CategoriaEntity>>

    @Query("SELECT * FROM Categorias WHERE id = :id")
    suspend fun getCategoriaById(id: Int): CategoriaEntity?

    @Query("""
        SELECT c.id, c.Nombre, c.ColorIcon, c.Icon, COUNT(p.id) AS cantidad
        FROM Categorias c
        LEFT JOIN Productos p ON c.id = p.CategoriaId
        GROUP BY c.id
    """)
    fun getCategoriasConConteo(): Flow<List<CategoriaConConteo>>

    @Transaction
    @Query("SELECT * FROM Categorias WHERE id = :categoriaId")
    suspend fun getCategoriaConProductos(categoriaId: Int): CategoriaConProductos?
}