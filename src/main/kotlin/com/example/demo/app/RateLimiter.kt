package com.example.demo.app

import java.util.concurrent.ConcurrentHashMap

class RateLimiter(private val limitPerMinute: Int) {
    private val counters = ConcurrentHashMap<String, Int>()
    private var currentMinute = minuteNow()

    fun allow(key: String): Boolean {
        val nowMin = minuteNow()
        if (nowMin != currentMinute) {
            counters.clear()
            currentMinute = nowMin
        }
        val c = (counters[key] ?: 0) + 1
        counters[key] = c
        return c <= limitPerMinute
    }

    private fun minuteNow(): Long = System.currentTimeMillis() / 60000
}