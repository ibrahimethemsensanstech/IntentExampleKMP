package com.ibrahimethemsen.intentexamplekmp

import android.R.attr.data
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.net.toUri

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}
fun getApplicationContext(): Context = ExampleApp.appContext

actual fun getPlatform(): Platform = AndroidPlatform()

actual fun openDialer(phoneNumber: String) {
    val context = getApplicationContext() // kendi context erişim methodun
    val intent = Intent(Intent.ACTION_DIAL).apply {
        data = "tel:$phoneNumber".toUri()
    }
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}