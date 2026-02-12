package com.example.wasmerror

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform