package com.example.gymapp.infrastructure.jpa

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalTime

@Entity
@Table(name = "gym_availabilities")
class GymAvailabilityJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gym_id", nullable = false)
    val gym: GymJpaEntity,

    @Column(nullable = false)
    val date: LocalDate,

    @Column(nullable = false)
    val sport: String,   // "badminton" など

    @Column(name = "start_time", nullable = false)
    val startTime: LocalTime,

    @Column(name = "end_time", nullable = false)
    val endTime: LocalTime,

    @Column(name = "is_available", nullable = false)
    val isAvailable: Boolean,

    @Column(columnDefinition = "text")
    val note: String? = null,
)
