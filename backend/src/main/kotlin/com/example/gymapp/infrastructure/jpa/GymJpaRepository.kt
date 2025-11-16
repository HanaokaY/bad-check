package com.example.gymapp.infrastructure.jpa

import org.springframework.data.jpa.repository.JpaRepository

interface GymJpaRepository : JpaRepository<GymJpaEntity, Long> {
    fun findByIdIn(ids: List<Long>): List<GymJpaEntity>
}
