package com.jetbrains.reptrack

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
