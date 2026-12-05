package com.example.babystock2.data

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.babystock2.data.dao.CategoriaDao
import com.example.babystock2.data.dao.ProductoDao
import com.example.babystock2.data.entity.CategoriaEntity
import com.example.babystock2.data.entity.ProductoEntity

@Database(entities = [CategoriaEntity::class, ProductoEntity::class], version = 2, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDataBase: RoomDatabase() {
    abstract fun CategoriaDao(): CategoriaDao
    abstract fun ProductoDao(): ProductoDao

    companion object{

        @Volatile
        private var INSTANCE: AppDataBase? = null


        fun getDataBase(context: Context): AppDataBase{
            return INSTANCE ?: synchronized(this){
                val instance = androidx.room.Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "BabyStock_DB"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                INSTANCE = instance
                instance
            }

        }

    }
}