package com.example.demo.infra

import com.example.demo.domain.WeatherRecord
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate

@Component
class ExternalWeatherClient {
    private fun restTemplate(): RestTemplate = RestTemplate()

    fun fetch(location: String): WeatherRecord {
        val url = "https://api.example.com/weather?query=" + location
        val res: ResponseEntity<Map<*, *>> = restTemplate().getForEntity(url, Map::class.java)
        val body = res.body ?: error("empty body")
        val temp = (body["temp"] as? Number)?.toDouble() ?: 0.0
        val cond = body["condition"]?.toString() ?: "UNKNOWN"
        return WeatherRecord(
            location = location,
            temperatureCelsius = temp,
            condition = cond,
        )
    }
}