package com.ormerlabs.carkmm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform