package com.example.gymapp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class GymBackendApplication

fun main(args: Array<String>) {
	runApplication<GymBackendApplication>(*args)
}
