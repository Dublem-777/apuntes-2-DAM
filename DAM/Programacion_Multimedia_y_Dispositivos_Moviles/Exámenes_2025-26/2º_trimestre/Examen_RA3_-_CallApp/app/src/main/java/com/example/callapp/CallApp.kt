package com.example.callapp

import android.app.Application
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class CallApp : Application() {

    private val applicationScope = CoroutineScope(SupervisorJob())

    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            this, AppDatabase::class.java, "call_history_db"
        ).addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                applicationScope.launch(Dispatchers.IO) {
                    val dao = database.callDao()
                    dao.insertCall(
                        Call(
                            phoneNumber = "666666666",
                            dateTime = "30/01/2026 10:00",
                            type = CallType.INCOMING
                        )
                    )
                    dao.insertCall(
                        Call(
                            phoneNumber = "612345678",
                            dateTime = "30/01/2026 11:30",
                            type = CallType.OUTGOING
                        )
                    )
                    dao.insertCall(
                        Call(
                            phoneNumber = "678678678",
                            dateTime = "30/01/2026 12:15",
                            type = CallType.MISSED
                        )
                    )
                }
            }
        }).build()
    }

    val callDao: CallDao by lazy { database.callDao() }

    override fun onCreate() {
        super.onCreate()
        applicationScope.launch(Dispatchers.IO) {
            callDao.countCalls()
        }
    }
}