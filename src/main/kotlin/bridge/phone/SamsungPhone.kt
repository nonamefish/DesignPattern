package bridge.phone

import bridge.operation_system.OperatingSystem
import logger

class SamsungPhone(os: OperatingSystem) : Phone("Samsung", os) {

    override fun showBrandFeatures() {
        logger.debug("=== Samsung 獨特功能 ===")
        logger.debug("- S Pen 觸控筆")
        logger.debug("- Samsung DeX 桌面模式")
        logger.debug("- 超快充電")
        logger.debug("- Edge Display 曲面螢幕")
    }

    override fun takePhoto() {
        logger.debug("Samsung 手機: 啟動 Galaxy 相機")
        os.takePhoto()
        logger.debug("Samsung 手機: 套用 Samsung 濾鏡")
    }

    // Samsung 專屬功能
    fun useSPen() {
        logger.debug("Samsung 手機: 使用 S Pen 做筆記和繪圖")
    }

    fun enableDeXMode() {
        logger.debug("Samsung 手機: 啟動 DeX 桌面模式")
    }

    fun fastCharge() {
        logger.debug("Samsung 手機: 超快充電中... ⚡")
    }
}