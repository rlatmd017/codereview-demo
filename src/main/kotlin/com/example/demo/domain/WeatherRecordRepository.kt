package com.example.demo.domain

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface WeatherRecordRepository : JpaRepository<WeatherRecord, Long> {
    fun findTop1ByLocationOrderByObservedAtDesc(location: String): WeatherRecord?
}