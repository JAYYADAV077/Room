package com.example.room

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(entities = [ContactTable::class], version = 1)
abstract class ContactDb: RoomDatabase(){

    companion object {
        const val NAME = "ContactDb"
    }

    abstract fun getContactDao(): ContactDao
}
