package com.example.gymapp.domain.repository

import com.example.gymapp.domain.model.GymAvailability
import com.example.gymapp.domain.model.Sport
import java.time.LocalDate

interface GymAvailabilityRepository {
    fun findByDateAndSport(date: LocalDate, sport: Sport): List<GymAvailability>
}
