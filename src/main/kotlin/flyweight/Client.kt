package flyweight

import flyweight.character.CharacterAppearance
import flyweight.character.CharacterAppearanceFactory
import flyweight.character.CharacterType

/**
 * Client 類演示 Flyweight Pattern 的使用
 * 在遊戲中創建大量角色，共享相同的外觀數據
 */
fun main() {
    println("=== Flyweight Pattern Demo ===")
    
    val factory = CharacterAppearanceFactory()
    
    // 創建大量角色，共享相同的外觀數據
    val characters = mutableListOf<CharacterAppearance>()
    
    // 創建 1000 個戰士角色
    repeat(1000) { index ->
        val character = factory.getCharacterAppearance(CharacterType.WARRIOR)
        characters.add(character)
    }
    
    // 創建 1000 個法師角色
    repeat(1000) { index ->
        val character = factory.getCharacterAppearance(CharacterType.MAGE)
        characters.add(character)
    }
    
    // 創建 1000 個弓箭手角色
    repeat(1000) { index ->
        val character = factory.getCharacterAppearance(CharacterType.ARCHER)
        characters.add(character)
    }
    
    println("創建了 ${characters.size} 個角色")
    println("實際的外觀對象數量: ${factory.getFlyweightCount()}")
    println("內存節省: ${(characters.size - factory.getFlyweightCount())} 個對象")
    
    // 演示不同角色的外觀
    println("\n=== 角色外觀展示 ===")
    val warrior = factory.getCharacterAppearance(CharacterType.WARRIOR)
    val mage = factory.getCharacterAppearance(CharacterType.MAGE)
    val archer = factory.getCharacterAppearance(CharacterType.ARCHER)
    
    println("戰士外觀: ${warrior.getAppearance()}")
    println("法師外觀: ${mage.getAppearance()}")
    println("弓箭手外觀: ${archer.getAppearance()}")
    
    // 演示外觀對象的重用
    println("\n=== 外觀對象重用驗證 ===")
    val warrior2 = factory.getCharacterAppearance(CharacterType.WARRIOR)
    println("兩個戰士外觀對象是否相同: ${warrior === warrior2}")
    println("重用後的總外觀對象數量: ${factory.getFlyweightCount()}")
}
