package flyweight.character

/**
 * Character 類
 * 代表遊戲中的具體角色實例
 * 包含外部狀態（位置、等級等）和對 Flyweight 對象的引用
 */
class Character(
    private val appearance: CharacterAppearance,
    private var position: String,
    private var level: Int,
    private val name: String
) {
    
    /**
     * 獲取角色名稱
     */
    fun getName(): String = name
    
    /**
     * 獲取角色位置
     */
    fun getPosition(): String = position
    
    /**
     * 設置角色位置
     */
    fun setPosition(newPosition: String) {
        position = newPosition
    }
    
    /**
     * 獲取角色等級
     */
    fun getLevel(): Int = level
    
    /**
     * 設置角色等級
     */
    fun setLevel(newLevel: Int) {
        level = newLevel
    }
    
    /**
     * 渲染角色
     * 使用 Flyweight 對象的共享狀態和角色的外部狀態
     */
    fun render() {
        println("=== 角色信息 ===")
        println("名稱: $name")
        println("位置: $position")
        println("等級: $level")
        appearance.render(position, level)
        println()
    }
    
    /**
     * 獲取角色外觀描述
     */
    fun getAppearanceDescription(): String {
        return appearance.getAppearance()
    }
}
