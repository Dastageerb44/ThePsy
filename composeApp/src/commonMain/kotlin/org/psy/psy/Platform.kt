package org.psy.psy

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
