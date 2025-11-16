package com.example.gymapp.infrastructure.jpa

import com.example.gymapp.domain.model.Gym
import com.example.gymapp.domain.repository.GymRepository
import org.springframework.stereotype.Repository

@Repository
class GymRepositoryImpl(
    private val gymJpaRepository: GymJpaRepository
) : GymRepository {

    override fun findByIds(ids: List<Long>): List<Gym> {
        if (ids.isEmpty()) return emptyList()
        return gymJpaRepository.findByIdIn(ids).map {
            Gym(
                id = it.id!!,
                name = it.name,
                address = it.address,
                url = it.url
            )
        }
    }
}
