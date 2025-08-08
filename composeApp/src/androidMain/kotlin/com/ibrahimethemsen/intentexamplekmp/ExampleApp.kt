package com.ibrahimethemsen.intentexamplekmp

import android.app.Application
import android.content.Context

class ExampleApp : Application() {
    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext
    }

    companion object {
        lateinit var appContext: Context
            private set
    }
}