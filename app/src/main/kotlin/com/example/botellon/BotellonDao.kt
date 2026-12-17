package com.example.botellon

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Dao
interface BotellonDao {

    // Insert a new daily record (or replace if exists for the same date)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: BotellonRecord)

    // Get all records ordered by date descending
    @Query("SELECT * FROM botellon_table ORDER BY date DESC")
    fun getAllRecords(): List<BotellonRecord>

    // Reset all data (clear table)
    @Query("DELETE FROM botellon_table")
    suspend fun resetData()

    // Get today's record; if none, return a default record with zeros
    @Query("SELECT * FROM botellon_table WHERE date = :todayDate")
    suspend fun getTodayRecord(todayDate: String): BotellonRecord?

    // Helper to insert/update today's record atomically
    suspend fun upsertTodayRecord(sold: Int, paid: Int, pending: Int, pending7500: Int = 0) {
        // First, clean records older than 15 days to respect the 15-day retention policy
        val calendar = java.util.Calendar.getInstance()
        calendar.add(java.util.Calendar.DAY_OF_MONTH, -15)
        val fifteenDaysAgo = java.text.SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(calendar.time)
        cleanOldRecords(fifteenDaysAgo)

        val today = java.text.SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val existing = getTodayRecord(today)
        if (existing != null) {
            // Update existing
            val updated = BotellonRecord(
                id = existing.id,
                date = today,
                sold = existing.sold + sold,
                paid = existing.paid + paid,
                pending = existing.pending + pending,
                pending7500 = existing.pending7500 + pending7500
            )
            insertRecord(updated)
        } else {
            val newRecord = BotellonRecord(
                id = 0,
                date = today,
                sold = sold,
                paid = paid,
                pending = pending,
                pending7500 = pending7500
            )
            insertRecord(newRecord)
        }
    }

    // Clean records older than the given date (used for 15‑day retention)
    @Query("DELETE FROM botellon_table WHERE date < :fifteenDaysAgo")
    suspend fun cleanOldRecords(fifteenDaysAgo: String)
}
