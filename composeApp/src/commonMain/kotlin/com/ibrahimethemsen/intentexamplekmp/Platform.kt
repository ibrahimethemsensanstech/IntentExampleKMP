package com.ibrahimethemsen.intentexamplekmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect fun openDialer(phoneNumber: String)
