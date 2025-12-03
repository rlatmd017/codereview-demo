package com.example.demo.api.dto

import com.example.demo.domain.WeatherRecord
import java.time.Instant

data class WeatherResponse(
    val location: String,
    val temperatureCelsius: Double,
    val condition: String,
    val observedAt: Instant,
) {
    companion object {
        fun from(entity: WeatherRecord) = WeatherResponse(
            location = entity.location,
            temperatureCelsius = entity.temperatureCelsius,
            condition = entity.condition,
            observedAt = entity.observedAt
        )
    }
}