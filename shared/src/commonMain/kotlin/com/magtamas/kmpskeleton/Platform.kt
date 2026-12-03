package com.magtamas.kmpskeleton

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
