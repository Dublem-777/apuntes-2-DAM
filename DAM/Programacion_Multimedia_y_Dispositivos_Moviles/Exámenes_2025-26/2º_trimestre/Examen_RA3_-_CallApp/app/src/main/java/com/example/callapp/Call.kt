package com.example.callapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calls")
data class Call(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val phoneNumber: String,
    val dateTime: String,
    val type: CallType
)