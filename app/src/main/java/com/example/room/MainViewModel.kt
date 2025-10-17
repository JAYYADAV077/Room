package com.example.room

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    val contactDao = MainApplication.contactDb.getContactDao()  // obj of Dao

    val data: LiveData<List<ContactTable>> = contactDao.getAllContact()  // Dao fun get all data from room

    fun addContact(contactTable: ContactTable){
        viewModelScope.launch(Dispatchers.IO) {
            contactDao.addContact(contactTable = contactTable)
        }
    }

    fun deleteContact(id: Int){
        viewModelScope.launch (Dispatchers.IO){
            contactDao.deleteContact(id = id)
        }
    }

    fun update(contactTable: ContactTable){
        viewModelScope.launch (Dispatchers.IO){
            contactDao.update(contactTable = contactTable)
        }
    }

}