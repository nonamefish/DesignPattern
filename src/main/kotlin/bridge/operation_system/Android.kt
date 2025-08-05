package bridge.operation_system

import logger

class Android : OperatingSystem {
    override fun boot() {
        logger.debug("Android 系統啟動中...")
    }

    override fun makeCall(number: String) {
        logger.debug("Android: 使用電話 app 撥打 $number")
    }

    override fun sendMessage(message: String) {
        logger.debug("Android: 使用 Google Messages 發送: $message")
    }

    override fun installApp(appName: String) {
        logger.debug("Android: 從 Google Play 安裝 $appName")
    }

    override fun takePhoto() {
        logger.debug("Android: 使用相機 app 拍照，Google 相片處理")
    }

    override fun shutdown() {
        logger.debug("Android 系統關機")
    }
}