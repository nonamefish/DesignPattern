package flyweight.character

/**
 * Flyweight Factory
 * 負責創建和管理 Flyweight 對象
 * 確保相同內在狀態的對象只被創建一次
 */
class CharacterAppearanceFactory {
    
    // 緩存已創建的 Flyweight 對象
    private val flyweights = mutableMapOf<CharacterType, CharacterAppearance>()
    
    /**
     * 獲取角色外觀對象
     * 如果已存在相同類型的對象，則返回緩存中的對象
     * 否則創建新的對象並緩存
     * 
     * @param characterType 角色類型
     * @return 角色外觀對象
     */
    fun getCharacterAppearance(characterType: CharacterType): CharacterAppearance {
        return flyweights.getOrPut(characterType) {
            createCharacterAppearance(characterType)
        }
    }
    
    /**
     * 創建新的角色外觀對象
     * 
     * @param characterType 角色類型
     * @return 新創建的角色外觀對象
     */
    private fun createCharacterAppearance(characterType: CharacterType): CharacterAppearance {
        return when (characterType) {
            CharacterType.WARRIOR -> ConcreteCharacterAppearance(
                characterType = CharacterType.WARRIOR,
                model = "warrior_model.obj",
                texture = "warrior_texture.png",
                animation = "warrior_animations.anim"
            )
            CharacterType.MAGE -> ConcreteCharacterAppearance(
                characterType = CharacterType.MAGE,
                model = "mage_model.obj",
                texture = "mage_texture.png",
                animation = "mage_animations.anim"
            )
            CharacterType.ARCHER -> ConcreteCharacterAppearance(
                characterType = CharacterType.ARCHER,
                model = "archer_model.obj",
                texture = "archer_texture.png",
                animation = "archer_animations.anim"
            )
        }
    }
    
    /**
     * 獲取當前緩存的 Flyweight 對象數量
     * 
     * @return 緩存中的對象數量
     */
    fun getFlyweightCount(): Int = flyweights.size
    
    /**
     * 清空緩存
     */
    fun clearCache() {
        flyweights.clear()
    }
    
    /**
     * 獲取所有已創建的 Flyweight 對象
     * 
     * @return 所有 Flyweight 對象的集合
     */
    fun getAllFlyweights(): Collection<CharacterAppearance> = flyweights.values
}
