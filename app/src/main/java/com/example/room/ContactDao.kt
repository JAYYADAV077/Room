package com.example.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface ContactDao {

    @Query("SELECT * FROM ContactTable ORDER BY id DESC")
    fun getAllContact(): LiveData<List<ContactTable>>

    @Insert
    fun addContact(contactTable: ContactTable)

    @Query("DELETE FROM ContactTable where id = :id")
    fun deleteContact(id: Int)

    @Update
    fun update(contactTable: ContactTable)
}