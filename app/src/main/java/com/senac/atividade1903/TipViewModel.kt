package com.senac.atividade1903

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TipViewModel : ViewModel() {

    var billAmount by mutableStateOf("")
        private set

    var tipPercent by mutableStateOf(18f)
        private set

    fun updateBill(value: String) {
        billAmount = value
    }

    fun updatePercent(value: Float) {
        tipPercent = value
    }

    // 🔥 Conversão segura
    private fun getBillValue(): Double {
        return billAmount
            .replace(",", ".")
            .toDoubleOrNull() ?: 0.0
    }

    fun calculateTip(percent: Float): Double {
        val bill = getBillValue()
        return bill * percent / 100
    }

    fun calculateTotalWithPercent(percent: Float): Double {
        val bill = getBillValue()
        return bill + (bill * percent / 100)
    }
}