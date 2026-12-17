package com.example.botellon

import android.content.Context

class BotellonRepository(private val database: BotellonDatabase) {

    val dao = database.botellonDao()

    suspend fun upsertToday(sold: Int, paid: Int, pending: Int, pending7500: Int = 0) {
        dao.upsertTodayRecord(sold, paid, pending, pending7500)
    }

    fun getAllRecords(): List<BotellonRecord> {
        return dao.getAllRecords()
    }

    suspend fun resetData() {
        dao.resetData()
    }

    // Export all records as CSV string
    fun exportData(): String {
        val records = dao.getAllRecords()
        val sb = StringBuilder()
        sb.append("id,date,sold,paid,pending,pending7500\n")
        for (r in records) {
            sb.append("${r.id},${r.date},${r.sold},${r.paid},${r.pending},${r.pending7500}\n")
        }
        return sb.toString()
    }

    // Build a single instance per repository
    companion object {
        fun getInstance(context: Context): BotellonRepository {
            val db = BotellonDatabase.getInstance(context)
            return BotellonRepository(db)
        }
    }
}
