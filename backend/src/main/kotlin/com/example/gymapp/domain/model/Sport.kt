package com.example.gymapp.domain.model

@JvmInline
value class Sport(val value: String) {
    companion object {
        val BADMINTON = Sport("badminton")
        // 将来他の種目も増やせる
    }
}
