package com.example.gymapp.presentation.api

import com.example.gymapp.domain.model.Sport
import com.example.gymapp.usecase.FindAvailableGymsUseCase
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDate

@RestController
class GymQueryController(
    private val findAvailableGymsUseCase: FindAvailableGymsUseCase
) {

    @GetMapping("/api/gyms/available")
    fun getAvailableGyms(
        @RequestParam date: String,
        @RequestParam(required = false, defaultValue = "badminton") sport: String
    ): AvailableGymsResponse {
        val localDate = LocalDate.parse(date)
        val sportVo = Sport(sport)

        val result = findAvailableGymsUseCase.handle(localDate, sportVo)

        return AvailableGymsResponse(
            date = localDate.toString(),
            sport = sportVo.value,
            gyms = result.map {
                AvailableGymsResponse.GymResponse(
                    gymId = it.gymId,
                    name = it.gymName,
                    slots = it.slots.map { s ->
                        AvailableGymsResponse.SlotResponse(
                            startTime = s.startTime.toString(),
                            endTime = s.endTime.toString(),
                            isAvailable = s.isAvailable,
                            note = s.note
                        )
                    }
                )
            }
        )
    }
}
