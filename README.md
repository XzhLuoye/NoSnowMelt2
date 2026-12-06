# No Snow Melt

一个 NeoForge 1.21.1 小模组：**光源不再融化积雪（以及冰）**。

原版里雪层在随机刻时，只要位置上的**方块光 > 11** 就会被移除（阳光不参与这个判断，所以「光照融雪」实际指的是火把、萤石、岩浆、南瓜灯这类方块光源）。

## 它改了什么

| 目标方法 | 效果 |
| --- | --- |
| `net.minecraft.world.level.block.SnowLayerBlock#randomTick` | 取消 → 雪层不再被光照移除 |
| `net.minecraft.world.level.block.IceBlock#randomTick` | 取消 → 冰不会光照融化成水 |

只想要「只关雪、保留冰融化」：把 `src/main/resources/nosnowmelt.mixins.json` 里
`"IceBlockMixin"` 那一行删掉即可（Java 文件留着不影响，因为 mixin 只在被 json 收录时才生效；
不过为了干净也可以直接删掉 `IceBlockMixin.java`）。

## 目录结构

```
src/main/java/com/example/nosnowmelt/
├── NoSnowMelt.java              @Mod 入口（空壳，只为让 FML 认识这个 mod）
└── mixin/
    ├── SnowLayerBlockMixin.java 关键的那 6 行
    └── IceBlockMixin.java       可选
src/main/resources/
└── nosnowmelt.mixins.json      mixin 配置（package / mixins 列表 / JAVA_21）
src/main/templates/META-INF/neoforge.mods.toml  含 [[mixins]] 声明
```

**mixin 生效的三个必要条件是：**

1. `nosnowmelt.mixins.json` 在 jar 根目录；
2. json 里的 `package` 和 mixin 类实际包名一致；
3. `neoforge.mods.toml` 里有 `[[mixins]] config="nosnowmelt.mixins.json"` ← 最容易漏的一条。

## 构建 / 运行

```powershell
.\gradlew build          # 产物：build/libs/nosnowmelt-1.0.0.jar
.\gradlew runClient      # 开发环境启动客户端（第一次要下载 MC 资源，较慢）
```

需要 **JDK 21**（`java -version` 确认）。Gradle 由 wrapper 自带。

## 进游戏验证

1. 创造模式，放一排雪层，在旁边放火把 / 萤石 / 南瓜灯，或直接倒一桶岩浆；
2. `/gamerule randomTickSpeed 200` 加速随机刻；
3. 等几秒，雪层应当原地不动（关掉模组时会很快消失）；
4. 顺便看一眼冰块、以及雪层上是否有雪球掉落（取消后不再掉落，属预期）。

## 注意

- mixin 只改了服务端逻辑（`ServerLevel`），多人服务器装服务端即可；但 NeoForge 默认要求两端 mod 列表一致，正常发布时两端都装。
- 如果编译报 `package org.spongepowered.asm.mixin does not exist`，打开 `build.gradle` 里注释掉的两行 mixin 依赖即可。
- 与其它也改 `SnowLayerBlock` 的模组（季节类、温度类）可能互相覆盖，装之前先确认。
