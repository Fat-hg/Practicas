package com.example.examen_unidad2.data.local.dao


import androidx.room.*
import com.example.examen.data.local.entity.FormEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface FormDao {
    @Query("SELECT * FROM form_entries ORDER BY id DESC")
    fun getAllEntries(): Flow<List<FormEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: FormEntry)

    @Delete
    suspend fun deleteEntry(entry: FormEntry)

    @Query("DELETE FROM form_entries")
    suspend fun deleteAllEntries()
}