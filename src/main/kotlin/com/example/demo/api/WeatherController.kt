package com.example.demo.api

import com.example.demo.api.dto.WeatherResponse
import com.example.demo.app.WeatherService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class WeatherController(private val weatherService: WeatherService) {
    @GetMapping("/api/weather/current")
    fun current(
        @RequestParam("location") location: String,
        @RequestHeader("X-User-Key") userKey: String
    ): WeatherResponse = WeatherResponse.from(weatherService.getCurrent(location, userKey))
}