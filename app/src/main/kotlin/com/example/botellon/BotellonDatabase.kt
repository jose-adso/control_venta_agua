package com.example.botellon

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [BotellonRecord::class], version = 2, exportSchema = false)
abstract class BotellonDatabase : RoomDatabase() {

    abstract fun botellonDao(): BotellonDao

    companion object {
        @Volatile
        private var INSTANCE: BotellonDatabase? = null

        fun getInstance(context: Context): BotellonDatabase {
            return INSTANCE ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    BotellonDatabase::class.java,
                    "botellon-db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = db
                db
            }
        }
    }
}
