package com.example.gymapp.domain.model

import java.time.LocalDate

data class GymAvailability(
    val id: Long,
    val gymId: Long,
    val date: LocalDate,
    val sport: Sport,
    val timeRange: TimeRange,
    val isAvailable: Boolean,
    val note: String?
)
