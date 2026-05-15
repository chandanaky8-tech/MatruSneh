package com.matrusneh.app.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.matrusneh.app.model.KickEvent

@Dao
interface KickEventDao {

    @Insert
    suspend fun insert(kickEvent: KickEvent)

    @Query("SELECT * FROM kick_events ORDER BY timestamp DESC")
    fun getAllKicks(): LiveData<List<KickEvent>>

    @Query("SELECT * FROM kick_events WHERE date = :date ORDER BY timestamp ASC")
    fun getKicksByDate(date: String): LiveData<List<KickEvent>>

    @Query("SELECT COUNT(*) FROM kick_events WHERE date = :date")
    suspend fun getKickCountForDate(date: String): Int

    @Query("SELECT hour, COUNT(*) as count FROM kick_events WHERE date >= :weekAgo GROUP BY date, hour ORDER BY date ASC, hour ASC")
    suspend fun getKicksPerHourLastWeek(weekAgo: String): List<KickPerHour>

    @Query("DELETE FROM kick_events WHERE date = :date")
    suspend fun deleteKicksForDate(date: String)

    @Query("SELECT timestamp FROM kick_events ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLastKickTimestamp(): Long?
}

data class KickPerHour(
    val hour: Int,
    val count: Int
)
