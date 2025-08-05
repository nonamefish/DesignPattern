package bridge.phone

import bridge.operation_system.OperatingSystem
import logger

class ApplePhone(os: OperatingSystem) : Phone("Apple", os) {

    override fun showBrandFeatures() {
        logger.debug("=== Apple 獨特功能 ===")
        logger.debug("- Face ID 面部辨識")
        logger.debug("- Siri 語音助手")
        logger.debug("- AirDrop 快速分享")
    }

    override fun takePhoto() {
        logger.debug("Apple 手機: 啟動專業相機模式")
        os.takePhoto()
        logger.debug("Apple 手機: 自動同步至 iCloud")
    }

    // Apple 專屬功能
    fun useAirDrop() {
        logger.debug("Apple 手機: 使用 AirDrop 分享檔案")
    }

    fun activateSiri() {
        logger.debug("Apple 手機: Hey Siri! 幫我設定提醒")
    }

    fun useFaceID() {
        logger.debug("Apple 手機: Face ID 解鎖成功 ✓")
    }
}