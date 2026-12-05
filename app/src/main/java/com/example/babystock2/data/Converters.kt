package com.example.babystock2.data

import androidx.room.TypeConverter
import com.example.babystock2.data.entity.UnidadMedida

class Converters {
    @TypeConverter
    fun toUnidadMedida(value: String): UnidadMedida{
        return enumValueOf<UnidadMedida>(value)
    }

    @TypeConverter
    fun fromUnidadMedida(value: UnidadMedida): String{
        return value.name
    }
}