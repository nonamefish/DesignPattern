package bridge.operation_system

interface OperatingSystem {
    fun boot()
    fun makeCall(number: String)
    fun sendMessage(message: String)
    fun installApp(appName: String)
    fun takePhoto()
    fun shutdown()
}
