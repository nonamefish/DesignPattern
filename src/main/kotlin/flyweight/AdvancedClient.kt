package flyweight

import flyweight.character.*

/**
 * 進階 Client 類
 * 演示如何使用 Character 類創建具體的角色實例
 * 展示內在狀態和外在狀態的分離
 */
fun main() {
    println("=== Advanced Flyweight Pattern Demo ===")
    
    val factory = CharacterAppearanceFactory()
    
    // 創建具體的角色實例
    val characters = listOf(
        Character(
            appearance = factory.getCharacterAppearance(CharacterType.WARRIOR),
            position = "主城廣場",
            level = 50,
            name = "亞瑟王"
        ),
        Character(
            appearance = factory.getCharacterAppearance(CharacterType.WARRIOR),
            position = "競技場",
            level = 75,
            name = "斯巴達"
        ),
        Character(
            appearance = factory.getCharacterAppearance(CharacterType.MAGE),
            position = "魔法塔",
            level = 60,
            name = "甘道夫"
        ),
        Character(
            appearance = factory.getCharacterAppearance(CharacterType.MAGE),
            position = "圖書館",
            level = 45,
            name = "梅林"
        ),
        Character(
            appearance = factory.getCharacterAppearance(CharacterType.ARCHER),
            position = "森林",
            level = 55,
            name = "羅賓漢"
        ),
        Character(
            appearance = factory.getCharacterAppearance(CharacterType.ARCHER),
            position = "城牆",
            level = 40,
            name = "萊戈拉斯"
        )
    )
    
    println("創建了 ${characters.size} 個角色實例")
    println("實際的外觀對象數量: ${factory.getFlyweightCount()}")
    println("內存節省: ${(characters.size - factory.getFlyweightCount())} 個對象")
    
    // 渲染所有角色
    println("\n=== 角色渲染 ===")
    characters.forEach { character ->
        character.render()
    }
    
    // 演示角色狀態變化
    println("=== 角色狀態變化 ===")
    val arthur = characters[0]
    println("${arthur.getName()} 初始位置: ${arthur.getPosition()}")
    arthur.setPosition("戰場前線")
    arthur.setLevel(55)
    println("${arthur.getName()} 移動後位置: ${arthur.getPosition()}")
    println("${arthur.getName()} 升級後等級: ${arthur.getLevel()}")
    arthur.render()
    
    // 驗證外觀對象的重用
    println("=== 外觀對象重用驗證 ===")
    val warriorAppearance1 = characters[0].getAppearanceDescription()
    val warriorAppearance2 = characters[1].getAppearanceDescription()
    println("兩個戰士的外觀描述是否相同: ${warriorAppearance1 == warriorAppearance2}")
    
    // 展示所有可用的外觀類型
    println("\n=== 所有可用的外觀類型 ===")
    factory.getAllFlyweights().forEach { appearance ->
        println(appearance.getAppearance())
    }
    
    // 性能測試
    println("\n=== 性能測試 ===")
    val startTime = System.currentTimeMillis()
    
    // 創建 10000 個角色實例
    repeat(10000) { index ->
        val characterType = when (index % 3) {
            0 -> CharacterType.WARRIOR
            1 -> CharacterType.MAGE
            else -> CharacterType.ARCHER
        }
        
        Character(
            appearance = factory.getCharacterAppearance(characterType),
            position = "位置_$index",
            level = (index % 100) + 1,
            name = "角色_$index"
        )
    }
    
    val endTime = System.currentTimeMillis()
    println("創建 10000 個角色實例耗時: ${endTime - startTime}ms")
    println("最終外觀對象數量: ${factory.getFlyweightCount()}")
    println("內存節省比例: ${String.format("%.2f", (10000.0 - factory.getFlyweightCount()) / 10000.0 * 100)}%")
}
