package com.example.stockkeeper

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromPrioridad(priority: Prioridad): String {
        return priority.name
    }

    @TypeConverter
    fun toPrioridad(name: String): Prioridad {
        return Prioridad.valueOf(name)
    }

    @TypeConverter
    fun fromEstado(estado: EstadoProducto): String {
        return estado.name
    }

    @TypeConverter
    fun toEstado(name: String): EstadoProducto {
        return EstadoProducto.valueOf(name)
    }
}