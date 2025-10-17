package com.example.room

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class ContactTable(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val phone: String
)
