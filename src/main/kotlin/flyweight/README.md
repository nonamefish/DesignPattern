# Flyweight Pattern 實現

## 概述

Flyweight Pattern（享元模式）是一種結構型設計模式，用於減少創建對象的數量，從而減少內存使用和提高性能。它通過共享已經存在的對象來避免創建重複的對象。

## 核心概念

### 1. 內在狀態（Intrinsic State）
- 可以共享的狀態，不依賴於上下文
- 在我們的實現中：角色類型、模型、貼圖、動畫

### 2. 外在狀態（Extrinsic State）
- 不能共享的狀態，依賴於上下文
- 在我們的實現中：角色位置、等級、名稱

## 類結構

```
flyweight/
├── Client.kt                           # 演示類
├── README.md                           # 說明文檔
└── character/
    ├── CharacterType.kt                # 角色類型枚舉
    ├── CharacterAppearance.kt          # Flyweight 接口和實現
    ├── CharacterAppearanceFactory.kt   # Flyweight Factory
    └── Character.kt                    # 角色類（包含外部狀態）
```

## 主要組件

### 1. CharacterAppearance (Flyweight 接口)
- 定義角色外觀的共享接口
- 包含 `getAppearance()` 和 `render()` 方法

### 2. ConcreteCharacterAppearance (具體 Flyweight)
- 實現 CharacterAppearance 接口
- 包含內在狀態：角色類型、模型、貼圖、動畫

### 3. CharacterAppearanceFactory (Flyweight Factory)
- 管理 Flyweight 對象的創建和緩存
- 確保相同內在狀態的對象只被創建一次

### 4. Character (客戶端類)
- 包含外部狀態：位置、等級、名稱
- 持有對 Flyweight 對象的引用

## 使用場景

1. **遊戲開發**：大量角色共享相同的外觀資源
2. **文檔編輯器**：字符對象共享字體信息
3. **圖形系統**：圖形對象共享顏色、線型等屬性
4. **數據庫連接池**：重用數據庫連接對象

## 優點

1. **內存節省**：減少對象數量，節省內存空間
2. **性能提升**：減少對象創建和銷毀的開銷
3. **資源共享**：相同資源可以被多個對象共享

## 缺點

1. **複雜性增加**：需要區分內在狀態和外在狀態
2. **調試困難**：共享對象的狀態可能難以追蹤
3. **線程安全**：共享對象在多線程環境下需要額外的同步機制

## 運行示例

```bash
# 在項目根目錄執行
./gradlew run --args="flyweight.ClientKt"
```

## 輸出示例

```
=== Flyweight Pattern Demo ===
創建了 3000 個角色
實際的外觀對象數量: 3
內存節省: 2997 個對象

=== 角色外觀展示 ===
戰士外觀: 角色類型: WARRIOR, 模型: warrior_model.obj, 貼圖: warrior_texture.png, 動畫: warrior_animations.anim
法師外觀: 角色類型: MAGE, 模型: mage_model.obj, 貼圖: mage_texture.png, 動畫: mage_animations.anim
弓箭手外觀: 角色類型: ARCHER, 模型: archer_model.obj, 貼圖: archer_texture.png, 動畫: archer_animations.anim

=== 外觀對象重用驗證 ===
兩個戰士外觀對象是否相同: true
重用後的總外觀對象數量: 3
```

這個實現展示了 Flyweight Pattern 如何有效地管理大量對象的內存使用，通過共享相同的內在狀態來減少對象數量。
