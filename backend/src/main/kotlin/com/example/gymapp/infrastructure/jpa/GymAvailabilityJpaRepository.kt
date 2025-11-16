package com.example.gymapp.infrastructure.jpa

import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDate

interface GymAvailabilityJpaRepository : JpaRepository<GymAvailabilityJpaEntity, Long> {
    fun findByDateAndSport(date: LocalDate, sport: String): List<GymAvailabilityJpaEntity>
}
