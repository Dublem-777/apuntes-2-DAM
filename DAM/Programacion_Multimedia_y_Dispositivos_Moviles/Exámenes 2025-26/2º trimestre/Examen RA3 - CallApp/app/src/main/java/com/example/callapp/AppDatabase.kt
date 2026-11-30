package com.example.callapp

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Call::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun callDao(): CallDao
}