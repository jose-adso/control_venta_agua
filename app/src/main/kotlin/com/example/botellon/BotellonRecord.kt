package com.example.botellon

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "botellon_table")
data class BotellonRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "date") val date: String, // yyyy-MM-dd
    @ColumnInfo(name = "sold") val sold: Int,
    @ColumnInfo(name = "paid") val paid: Int,
    @ColumnInfo(name = "pending") val pending: Int,
    @ColumnInfo(name = "pending7500") val pending7500: Int = 0
)
