package com.example.room

import android.app.Application
import androidx.room.Room

class MainApplication : Application() {

    companion object {
        lateinit var contactDb: ContactDb //room object
    }

    override fun onCreate() {
        super.onCreate()
        contactDb = Room.databaseBuilder(
            applicationContext,
            ContactDb::class.java,
            ContactDb.NAME
        ).build()
    }
}