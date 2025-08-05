package bridge

import bridge.operation_system.Android
import bridge.operation_system.iOS
import bridge.phone.ApplePhone
import bridge.phone.SamsungPhone
import logger

fun main() {
    // ios + Samsung
    val ios = iOS()
    val iosSamsungPhone = SamsungPhone(ios)

    iosSamsungPhone.call("0806449")
    iosSamsungPhone.takePhoto()
    iosSamsungPhone.powerOff()

    logger.debug("================================")

    // android + Iphone
    val android = Android()
    val androidApplePhone = ApplePhone(android)

    androidApplePhone.call("1314520")
    androidApplePhone.useAirDrop()
    androidApplePhone.powerOff()
}