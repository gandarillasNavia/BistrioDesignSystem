package com.bistrio.ds

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform