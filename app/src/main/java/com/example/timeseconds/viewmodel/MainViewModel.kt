package com.example.timeseconds.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.timeseconds.model.TimeInterval

class MainViewModel : ViewModel() {

    var minutes by mutableStateOf("")
    var seconds by mutableStateOf("")

    var result by mutableStateOf("Результат появится здесь")
        private set

    fun calculate() {
        val m = minutes.toIntOrNull() ?: 0
        val s = seconds.toIntOrNull() ?: 0
        val time = TimeInterval(m, s)
        result = time.getInfo() + "\nВсего секунд: " + time.totalSeconds()
    }
}
