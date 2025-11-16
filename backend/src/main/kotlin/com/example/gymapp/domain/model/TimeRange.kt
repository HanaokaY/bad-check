package com.example.gymapp.domain.model

import java.time.LocalTime

data class TimeRange(
    val start: LocalTime,
    val end: LocalTime
) {
    init {
        require(start < end) { "start must be before end" }
    }
}
