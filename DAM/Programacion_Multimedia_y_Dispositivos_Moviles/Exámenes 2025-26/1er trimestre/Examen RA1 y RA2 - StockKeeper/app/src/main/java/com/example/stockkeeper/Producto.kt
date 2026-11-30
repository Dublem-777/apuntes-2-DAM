package com.example.stockkeeper

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Prioridad(val colorRes: Int, val label: String) {
    LOW(android.graphics.Color.GREEN, "Baja"),
    MEDIUM(android.graphics.Color.YELLOW, "Media"),
    HIGH(android.graphics.Color.RED, "Alta");

    fun next(): Prioridad {
        val values = Prioridad.entries.toTypedArray()
        return values[(ordinal + 1) % values.size]
    }
}

enum class EstadoProducto {
    IN_STOCK,
    DISCONTINUED
}

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val prioridad: Prioridad,
    val estado: EstadoProducto = EstadoProducto.IN_STOCK,
    val fecha: Long = System.currentTimeMillis()
)