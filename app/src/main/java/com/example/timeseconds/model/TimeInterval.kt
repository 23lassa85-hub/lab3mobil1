package com.example.timeseconds.model

class TimeInterval(
    private val minutes: Int,
    private val seconds: Int
) {
    fun getInfo(): String {
        return "Объект TimeInterval: $minutes мин. $seconds сек."
    }

    fun totalSeconds(): Int {
        return minutes * 60 + seconds
    }
}
