package bridge.phone

import bridge.operation_system.OperatingSystem
import logger

abstract class Phone(
    protected val brand: String,
    protected val os: OperatingSystem  // Bridge: 持有作業系統的引用
) {
    // 基本操作：委託給作業系統
    fun powerOn() {
        logger.debug("$brand 手機開機")
        os.boot()
    }

    fun powerOff() {
        logger.debug("$brand 手機準備關機")
        os.shutdown()
    }

    fun call(number: String) {
        logger.debug("$brand 手機撥打電話")
        os.makeCall(number)
    }

    fun sendSMS(message: String) {
        logger.debug("$brand 手機發送訊息")
        os.sendMessage(message)
    }

    fun installApp(appName: String) {
        logger.debug("$brand 手機安裝應用程式")
        os.installApp(appName)
    }

    // 抽象方法讓子類實作
    abstract fun showBrandFeatures()
    abstract fun takePhoto()
}