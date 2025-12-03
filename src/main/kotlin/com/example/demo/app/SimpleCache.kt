package com.example.demo.app

import java.util.concurrent.ConcurrentHashMap

class SimpleCache<V>(private val ttlMillis: Long) {
    private data class Entry<V>(val value: V, val expireAt: Long)

    private val map = ConcurrentHashMap<String, Entry<V>>()

    fun getOrPut(key: String, supplier: () -> V): V {
        val now = System.currentTimeMillis()
        val entry = map[key]
        if (entry != null && entry.expireAt > now) {
            return entry.value
        }
        val v = try {
            supplier()
        } catch (e: Exception) {
            throw e
        }
        map[key] = Entry(v, now + ttlMillis)
        return v
    }

    fun invalidate(key: String) {
        map.remove(key)
    }

    fun size(): Int = map.size
}