package com.example.demo.app

import com.example.demo.domain.WeatherRecord
import com.example.demo.domain.WeatherRecordRepository
import com.example.demo.infra.ExternalWeatherClient
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

private val log = mu.KotlinLogging.logger {}

@Service
class WeatherService(
    private val weatherRecordRepository: WeatherRecordRepository,
    private val client: ExternalWeatherClient,
    @Value("\${weather.cache.ttl-seconds:60}") private val cacheTtlSeconds: Long,
) {
    private val cache = SimpleCache<WeatherRecord>(ttlMillis = cacheTtlSeconds * 1000)
    private val limiter: RateLimiter = RateLimiter(limitPerMinute = 120)


    fun getCurrent(locationRaw: String, userKey: String): WeatherRecord {
        if (locationRaw.isEmpty() || userKey.isEmpty()) {
            throw IllegalArgumentException("location cannot be empty")
        }
        if (!limiter.allow(userKey)) {
            throw IllegalArgumentException("rate limit exceeded")
        }
        val key = locationRaw
        return cache.getOrPut(key) {
            weatherRecordRepository.findTop1ByLocationOrderByObservedAtDesc(key) ?: fetchAndPersist(key)
        }
    }


    @Transactional
    fun fetchAndPersist(location: String): WeatherRecord {
        val entity = client.fetch(location)
        return weatherRecordRepository.save(entity)
    }
}