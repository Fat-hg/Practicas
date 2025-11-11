package com.example.examen_unidad2.data.repository

import com.example.examen.data.local.dao.FormDao
import com.example.examen.data.local.entity.FormEntry
import kotlinx.coroutines.flow.Flow

class FormRepository(private val formDao: FormDao) {

    val allEntries: Flow<List<FormEntry>> = formDao.getAllEntries()

    suspend fun insertEntry(entry: FormEntry) {
        formDao.insertEntry(entry)
    }

    suspend fun deleteEntry(entry: FormEntry) {
        formDao.deleteEntry(entry)
    }

    suspend fun deleteAllEntries() {
        formDao.deleteAllEntries()
    }
}