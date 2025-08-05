package bridge.phone

import bridge.operation_system.OperatingSystem
import logger

class XiaomiPhone(os: OperatingSystem) : Phone("Xiaomi", os) {

    override fun showBrandFeatures() {
        logger.debug("=== Xiaomi 獨特功能 ===")
        logger.debug("- MIUI 客製化介面")
        logger.debug("- 小愛同學語音助手")
        logger.debug("- 超值性價比")
        logger.debug("- 67W 快充技術")
    }

    override fun takePhoto() {
        logger.debug("Xiaomi 手機: 啟動專業攝影模式")
        os.takePhoto()
        logger.debug("Xiaomi 手機: 套用 MIUI 相機優化")
    }

    // Xiaomi 專屬功能
    fun useXiaoAi() {
        logger.debug("Xiaomi 手機: 小愛同學，幫我播放音樂")
    }

    fun customizeMIUI() {
        logger.debug("Xiaomi 手機: 自訂 MIUI 主題和圖示")
    }

    fun turboCharge() {
        logger.debug("Xiaomi 手機: 67W 閃充中... ⚡⚡")
    }
}