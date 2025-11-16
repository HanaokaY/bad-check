package com.example.gymapp.presentation.api

data class AvailableGymsResponse(
    val date: String,
    val sport: String,
    val gyms: List<GymResponse>
) {
    data class GymResponse(
        val gymId: Long,
        val name: String,
        val slots: List<SlotResponse>
    )

    data class SlotResponse(
        val startTime: String,
        val endTime: String,
        val isAvailable: Boolean,
        val note: String?
    )
}
