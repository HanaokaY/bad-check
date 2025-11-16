package com.example.gymapp.infrastructure.jpa

import com.example.gymapp.domain.model.GymAvailability
import com.example.gymapp.domain.model.Sport
import com.example.gymapp.domain.model.TimeRange
import com.example.gymapp.domain.repository.GymAvailabilityRepository
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
class GymAvailabilityRepositoryImpl(
    private val gymAvailabilityJpaRepository: GymAvailabilityJpaRepository
) : GymAvailabilityRepository {

    override fun findByDateAndSport(date: LocalDate, sport: Sport): List<GymAvailability> {
        return gymAvailabilityJpaRepository.findByDateAndSport(date, sport.value).map {
            GymAvailability(
                id = it.id!!,
                gymId = it.gym.id!!,
                date = it.date,
                sport = Sport(it.sport),
                timeRange = TimeRange(it.startTime, it.endTime),
                isAvailable = it.isAvailable,
                note = it.note
            )
        }
    }
}
