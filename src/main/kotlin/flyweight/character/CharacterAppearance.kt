package flyweight.character

/**
 * Flyweight 接口
 * 定義角色外觀的共享接口
 */
interface CharacterAppearance {
    /**
     * 獲取角色外觀描述
     * @return 外觀描述字符串
     */
    fun getAppearance(): String
    
    /**
     * 渲染角色外觀
     * @param position 角色位置（外部狀態）
     * @param level 角色等級（外部狀態）
     */
    fun render(position: String, level: Int)
}

/**
 * 具體的 Flyweight 實現類
 * 包含角色的內在狀態（共享狀態）
 */
class ConcreteCharacterAppearance(
    private val characterType: CharacterType,
    private val model: String,
    private val texture: String,
    private val animation: String
) : CharacterAppearance {
    
    override fun getAppearance(): String {
        return "角色類型: $characterType, 模型: $model, 貼圖: $texture, 動畫: $animation"
    }
    
    override fun render(position: String, level: Int) {
        println("渲染 $characterType 角色 - 位置: $position, 等級: $level")
        println("使用模型: $model, 貼圖: $texture, 動畫: $animation")
    }
    
    /**
     * 獲取角色類型
     */
    fun getCharacterType(): CharacterType = characterType
}
