package com.example.botellon.paymentmodule

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class BotellonPaymentViewModel : ViewModel() {

    private val _pending7000 = MutableStateFlow(0)
    private val _pending7500 = MutableStateFlow(0)
    private val _pendingWater = MutableStateFlow(0)
    private val _cashAmount = MutableStateFlow(0)
    private val _transferAmount = MutableStateFlow(0)

    private val _quantities = MutableStateFlow(BotellonQuantities())
    val quantities: StateFlow<BotellonQuantities> = _quantities

    fun setPending7000(value: Int) {
        _pending7000.value = if (value < 0) 0 else value
        updateQuantities()
    }

    fun addPending7000(amount: Int = 1) {
        setPending7000(_pending7000.value + amount)
    }

    fun setPending7500(value: Int) {
        _pending7500.value = if (value < 0) 0 else value
        updateQuantities()
    }

    fun addPending7500(amount: Int = 1) {
        setPending7500(_pending7500.value + amount)
    }

    fun setPendingWater(value: Int) {
        _pendingWater.value = if (value < 0) 0 else value
        updateQuantities()
    }

    fun addPendingWater(amount: Int = 1) {
        setPendingWater(_pendingWater.value + amount)
    }

    fun setCashAmount(value: Int) {
        _cashAmount.value = if (value < 0) 0 else value
        updateQuantities()
    }

    fun addCashAmount(amount: Int) {
        setCashAmount(_cashAmount.value + amount)
    }

    fun setTransferAmount(value: Int) {
        _transferAmount.value = if (value < 0) 0 else value
        updateQuantities()
    }

    fun addTransferAmount(amount: Int) {
        setTransferAmount(_transferAmount.value + amount)
    }

    fun resetAll() {
        _pending7000.value = 0
        _pending7500.value = 0
        _pendingWater.value = 0
        _cashAmount.value = 0
        _transferAmount.value = 0
        updateQuantities()
    }

    private fun updateQuantities() {
        _quantities.value = BotellonQuantities(
            pending7000 = _pending7000.value,
            pending7500 = _pending7500.value,
            pendingWater = _pendingWater.value,
            cashAmount = _cashAmount.value,
            transferAmount = _transferAmount.value
        )
    }

    fun getTotalToPay(): Int = calculateTotalToPay(_quantities.value)
    fun getTotalPendingItems(): Int = calculateTotalPendingItems(_quantities.value)
    fun getBreakdown(): TypeBreakdown = calculateBreakdown(_quantities.value)
}
