package com.yasir.localmindai

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform