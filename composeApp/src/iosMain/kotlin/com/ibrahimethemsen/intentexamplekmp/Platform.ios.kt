package com.ibrahimethemsen.intentexamplekmp

import platform.Foundation.NSURL
import platform.UIKit.UIApplication
import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()

actual fun openDialer(phoneNumber: String) {
    val cleanNumber = phoneNumber.replace(" ", "")
    val url = NSURL(string = "tel:$cleanNumber")
    UIApplication.sharedApplication.openURL(url, options = emptyMap<Any?, Any?>(), completionHandler = null)
}