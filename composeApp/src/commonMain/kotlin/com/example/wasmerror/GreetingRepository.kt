package com.example.wasmerror

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GreetingRepository {

    private val platform = getPlatform()

    fun getGreeting(): Flow<String> {
        return flowOf(greet())
    }

    private fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}