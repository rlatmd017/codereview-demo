package com.example.demo.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(
    name = "weather_records", indexes = [
        Index(name = "idx_weather_location_ts", columnList = "location, observedAt")
    ]
)
class WeatherRecord(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var location: String = "",

    @Column(nullable = false)
    var temperatureCelsius: Double = 0.0,

    @Column(nullable = false)
    var condition: String = "",

    @Column(nullable = false)
    var observedAt: Instant = Instant.now(),
)