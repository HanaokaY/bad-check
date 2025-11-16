package com.example.gymapp.usecase

import com.example.gymapp.domain.model.Sport
import com.example.gymapp.domain.repository.GymAvailabilityRepository
import com.example.gymapp.domain.repository.GymRepository
import com.example.gymapp.usecase.dto.GymWithSlotsDto
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class FindAvailableGymsUseCase(
    private val gymRepository: GymRepository,
    private val gymAvailabilityRepository: GymAvailabilityRepository
) {

    fun handle(date: LocalDate, sport: Sport): List<GymWithSlotsDto> {
        val availabilities = gymAvailabilityRepository.findByDateAndSport(date, sport)
            .sortedWith(compareBy({ it.gymId }, { it.timeRange.start }))

        if (availabilities.isEmpty()) return emptyList()

        val gyms = gymRepository.findByIds(availabilities.map { it.gymId }.distinct())
        val gymMap = gyms.associateBy { it.id }

        return availabilities
            .groupBy { it.gymId }
            .mapNotNull { (gymId, avList) ->
                val gym = gymMap[gymId] ?: return@mapNotNull null
                GymWithSlotsDto(
                    gymId = gym.id,
                    gymName = gym.name,
                    slots = avList.map {
                        GymWithSlotsDto.SlotDto(
                            startTime = it.timeRange.start,
                            endTime = it.timeRange.end,
                            isAvailable = it.isAvailable,
                            note = it.note
                        )
                    }
                )
            }
    }
}
