package com.matrusneh.app.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.matrusneh.app.model.NutritionLog

@Dao
interface NutritionLogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(log: NutritionLog)

    @Query("SELECT * FROM nutrition_logs WHERE date = :date LIMIT 1")
    suspend fun getLogForDate(date: String): NutritionLog?

    @Query("SELECT * FROM nutrition_logs ORDER BY date DESC")
    fun getAllLogs(): LiveData<List<NutritionLog>>

    @Query("SELECT * FROM nutrition_logs WHERE date = :date LIMIT 1")
    fun getLogForDateLive(date: String): LiveData<NutritionLog?>
}
