package bridge.operation_system

import logger

class HarmonyOS : OperatingSystem {
    override fun boot() {
        logger.debug("HarmonyOS 系統啟動中...")
    }

    override fun makeCall(number: String) {
        logger.debug("HarmonyOS: 使用通話 app 撥打 $number")
    }

    override fun sendMessage(message: String) {
        logger.debug("HarmonyOS: 使用訊息 app 發送: $message")
    }

    override fun installApp(appName: String) {
        logger.debug("HarmonyOS: 從 AppGallery 安裝 $appName")
    }

    override fun takePhoto() {
        logger.debug("HarmonyOS: 使用相機拍照，華為影像處理")
    }

    override fun shutdown() {
        logger.debug("HarmonyOS 系統關機")
    }
}