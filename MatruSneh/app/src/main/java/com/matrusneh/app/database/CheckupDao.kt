package com.matrusneh.app.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.matrusneh.app.model.Checkup

@Dao
interface CheckupDao {

    @Insert
    suspend fun insert(checkup: Checkup)

    @Update
    suspend fun update(checkup: Checkup)

    @Delete
    suspend fun delete(checkup: Checkup)

    @Query("SELECT * FROM checkups ORDER BY scheduledDate ASC")
    fun getAllCheckups(): LiveData<List<Checkup>>

    @Query("SELECT * FROM checkups WHERE isCompleted = 0 ORDER BY scheduledDate ASC")
    fun getPendingCheckups(): LiveData<List<Checkup>>

    @Query("SELECT * FROM checkups WHERE scheduledDate BETWEEN :start AND :end")
    suspend fun getCheckupsInRange(start: Long, end: Long): List<Checkup>

    @Query("SELECT MIN(scheduledDate) FROM checkups WHERE isCompleted = 0 AND scheduledDate > :now")
    suspend fun getNextCheckupDate(now: Long): Long?
}
