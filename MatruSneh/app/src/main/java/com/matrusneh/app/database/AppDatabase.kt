package com.matrusneh.app.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.matrusneh.app.model.Checkup
import com.matrusneh.app.model.KickEvent
import com.matrusneh.app.model.NutritionLog

@Database(
    entities = [KickEvent::class, Checkup::class, NutritionLog::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun kickEventDao(): KickEventDao
    abstract fun checkupDao(): CheckupDao
    abstract fun nutritionLogDao(): NutritionLogDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "matru_sneh_db"
                ).fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
