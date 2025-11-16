package com.example.gymapp.usecase.dto

import java.time.LocalTime

data class GymWithSlotsDto(
    val gymId: Long,
    val gymName: String,
    val slots: List<SlotDto>
) {
    data class SlotDto(
        val startTime: LocalTime,
        val endTime: LocalTime,
        val isAvailable: Boolean,
        val note: String?
    )
}
