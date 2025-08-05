package bridge.operation_system

import logger

class iOS : OperatingSystem {
    override fun boot() {
        logger.debug("iOS 系統啟動中...")
    }

    override fun makeCall(number: String) {
        logger.debug("iOS: 使用 FaceTime 或電話 app 撥打 $number")
    }

    override fun sendMessage(message: String) {
        logger.debug("iOS: 使用 iMessage 發送: $message")
    }

    override fun installApp(appName: String) {
        logger.debug("iOS: 從 App Store 安裝 $appName")
    }

    override fun takePhoto() {
        logger.debug("iOS: 使用相機 app 拍照，套用 Smart HDR")
    }

    override fun shutdown() {
        logger.debug("iOS 系統關機")
    }
}