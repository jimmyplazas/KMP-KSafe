package dev.alejo.ksafekmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform