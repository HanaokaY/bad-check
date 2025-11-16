package com.example.gymapp.domain.repository

import com.example.gymapp.domain.model.Gym

interface GymRepository {
    fun findByIds(ids: List<Long>): List<Gym>
}
