package com.example.callapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CallViewModel(private val dao: CallDao) : ViewModel() {

    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber.asStateFlow()
    val callHistory = dao.getAllCalls().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onDigitClick(digit: String) {
        _phoneNumber.value += digit
    }

    fun onDeleteClick() {
        if (_phoneNumber.value.isNotEmpty()) {
            _phoneNumber.value = _phoneNumber.value.dropLast(1)
        }
    }

    fun onClearClick() {
        _phoneNumber.value = ""
    }

    fun saveCall(number: String, type: CallType) {
        if (number.isBlank()) return

        viewModelScope.launch {
            val currentDate =
                SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(Date())
            val call = Call(phoneNumber = number, dateTime = currentDate, type = type)
            dao.insertCall(call)
            _phoneNumber.value = ""
        }
    }
}