package com.example.botellon

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class BotellonViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BotellonRepository

    // Live data for UI
    private val _records = MutableLiveData<List<BotellonRecord>>()
    val records: LiveData<List<BotellonRecord>> = _records

    private val _todaySummary = MutableLiveData<TodaySummary>()
    val todaySummary: LiveData<TodaySummary> = _todaySummary

    init {
        repository = BotellonRepository.getInstance(application)
        // Load records on creation
        loadRecords()
    }

    private fun loadRecords() {
        val coroutineScope = CoroutineScope(Dispatchers.IO)
        coroutineScope.launch {
            val list = repository.getAllRecords()
            _records.postValue(list)
            updateTodaySummary(list)
        }
    }

    private fun updateTodaySummary(allRecords: List<BotellonRecord>) {
        val today = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
        val todayRecord = allRecords.find { it.date == today }
        if (todayRecord != null) {
            _todaySummary.postValue(TodaySummary(
                sold = todayRecord.sold,
                paid = todayRecord.paid,
                pending = todayRecord.pending,
                pending7500 = todayRecord.pending7500
            ))
        } else {
            _todaySummary.postValue(TodaySummary(0, 0, 0, 0))
        }
    }

    // Increment today's counts
    fun incrementToday(sold: Int = 0, paid: Int = 0, pending: Int = 0, pending7500: Int = 0) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.upsertToday(sold, paid, pending, pending7500)
            loadRecords() // refresh
        }
    }

    // Reset all data (clear database)
    fun resetAllData() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.resetData()
            _records.postValue(emptyList())
            _todaySummary.postValue(TodaySummary(0, 0, 0, 0))
        }
    }

    // Export data as CSV string
    fun exportData(): String {
        return repository.exportData()
    }

    // Data class for today summary UI
    data class TodaySummary(
        val sold: Int,
        val paid: Int,
        val pending: Int,
        val pending7500: Int = 0
    )
}
