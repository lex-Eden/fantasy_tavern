# 星盘物品右键逻辑：原理与写法

本文以本项目的 Forge `1.20.1-47.4.0` 环境为准，解释 `HoroscopeItem` 右键时做了什么，以及以后新增类似物品时应该按什么顺序写。

## 1. 最终目标

右键使用星盘后，应当：

1. 只在服务端执行游戏逻辑。
2. 主世界显示群系、时间、月相和玩家坐标。
3. 下界不允许使用星盘。
4. 其他维度显示维度 ID、群系和玩家坐标。
5. 所有文字根据客户端语言自动翻译。
6. 消息只发送一次，避免重复显示。

## 2. 整体执行流程

```text
玩家右键
  ↓
Item.use(...) 被调用
  ↓
取得玩家手中的 ItemStack
  ↓
判断当前是客户端还是服务端
  ↓
服务端读取维度、群系、时间等数据
  ↓
生成可翻译的 Component
  ↓
把 Component 发送给玩家
  ↓
返回 InteractionResultHolder
```

可以把 `use(...)` 分成四步：

```text
判断逻辑端 → 读取数据 → 组装消息 → 发送并返回结果
```

## 3. 方法签名

```java
@Override
public InteractionResultHolder<ItemStack> use(
        Level level,
        Player player,
        InteractionHand hand
) {
    ItemStack stack = player.getItemInHand(hand);

    // 使用物品的逻辑

    return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
}
```

### 参数

- `Level level`：当前逻辑端的世界对象。
- `Player player`：使用物品的玩家。
- `InteractionHand hand`：使用哪只手，可能是主手或副手。

### 返回值

`InteractionResultHolder<ItemStack>` 包含两部分：

- `ItemStack`：使用后返回给游戏的物品堆栈。
- `InteractionResult`：这次右键是否被物品处理。

`sidedSuccess(...)` 方便同时处理客户端和服务端：

```text
客户端：InteractionResult.SUCCESS
服务端：InteractionResult.CONSUME
```

它不会自动发送消息，也不会自动执行物品逻辑。它只是返回右键结果。

建议始终添加 `@Override`。这样如果方法签名写错，编译器会立即报告。

## 4. 客户端与服务端

这是 Minecraft 模组开发中最重要的概念之一。

```java
if (level.isClientSide) {
    // 客户端逻辑：界面、粒子、音效、Tooltip 等
}
```

```java
if (!level.isClientSide) {
    // 服务端逻辑：效果、掉落、任务、世界状态等
}
```

物品的 `use(...)` 通常会在客户端和服务端都进入。不要在两边同时发送同一条消息，否则玩家可能看到两条。

在本项目中，建议在服务端计算并调用：

```java
player.displayClientMessage(message, false);
```

服务端调用这个方法时，会把消息发送给对应玩家的客户端。

客户端主要负责：

- 根据当前语言解析 `Component.translatable(...)`。
- 显示聊天栏、动作栏和 Tooltip。
- 播放只有客户端需要的视觉效果。

## 5. 判断维度

`level.dimension()` 返回当前维度的注册键：

```java
if (level.dimension() == Level.OVERWORLD) {
    // 主世界
} else if (level.dimension() == Level.NETHER) {
    // 下界
} else {
    // 末地或其他模组维度
}
```

常见维度常量：

```text
Level.OVERWORLD
Level.NETHER
Level.END
```

输出维度 ID：

```java
String dimensionName = level.dimension().location().toString();
```

结果为：

```text
minecraft:overworld
minecraft:the_nether
minecraft:the_end
```

### 维度和群系的区别

- 维度：主世界、下界、末地等。
- 群系：主世界里的平原、森林、沙漠等。

主世界内部包含许多群系，因此“主世界群系”和“主世界维度”不是同一个层级。

## 6. 读取玩家位置的群系

```java
BlockPos pos = player.blockPosition();
Holder<Biome> biome = level.getBiome(pos);
```

执行顺序：

```text
player.blockPosition()
  ↓
取得玩家脚部的方块坐标 BlockPos
  ↓
level.getBiome(pos)
  ↓
取得该位置的 Holder<Biome>
```

`BlockPos` 只保存整数方块坐标：

```java
int x = pos.getX();
int y = pos.getY();
int z = pos.getZ();
```

`Holder<Biome>` 是群系注册项的引用，不等于一个普通字符串。它还可以用于：

```java
Biome biomeData = biome.value();
boolean isForest = biome.is(BiomeTags.IS_FOREST);
```

## 7. 把群系转换成自动翻译的名称

```java
Component biomeDisplayName = biome.unwrapKey()
        .map(key -> Component.translatable(
                "biome." + key.location().getNamespace()
                        + "." + key.location().getPath()))
        .orElse(Component.translatable(
                "message.fantasy_tavern.unknown_biome"));
```

执行过程：

1. `unwrapKey()` 尝试取得群系注册键。
2. 有注册键时，`map(...)` 把注册键转换为翻译键。
3. 没有注册键时，`orElse(...)` 使用“未知群系”。

例如玩家位于平原：

```text
namespace = minecraft
path = plains
```

拼接出的翻译键是：

```text
biome.minecraft.plains
```

中文客户端显示“平原”，英文客户端显示“Plains”。

自定义群系的翻译键通常也是：

```text
biome.<命名空间>.<群系路径>
```

## 8. Minecraft 时间转换

`level.getDayTime()` 返回世界累计时间，会不断增长：

```java
long totalDayTime = level.getDayTime();
```

Minecraft 一天有 `24000` tick，因此：

```java
long timeOfDay = totalDayTime % 24000L;
long dayCount = totalDayTime / 24000L;
```

- `timeOfDay`：当前一天中的时间，范围是 `0～23999`。
- `dayCount`：世界已经经过的完整天数。

Minecraft 一天从 `06:00` 开始：

```text
0     → 06:00
6000  → 12:00
12000 → 18:00
18000 → 00:00
```

转换成现实时钟格式：

```java
int hour = (int) ((timeOfDay / 1000L + 6L) % 24L);
int minute = (int) ((timeOfDay % 1000L) * 60L / 1000L);

String timeText = String.format(
        Locale.ROOT,
        "%02d:%02d",
        hour,
        minute
);
```

`%02d` 表示输出至少两位整数，不足两位补零。

### “现实时间”的两种含义

如果只是把 Minecraft 时间显示成现实时钟格式，以上代码就够了。

如果要在游戏中显示电脑当前的真实日期和时间，则需要使用 Java 时间 API：

```java
LocalDateTime now = LocalDateTime.now();
String realTime = now.format(
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
);
```

Minecraft 游戏时间不会自动对应现实日期。若要建立映射，必须自行定义规则，例如：

- 世界第 0 天对应某个现实日期。
- 一个 Minecraft 日等于一个现实日期。
- 一个 Minecraft 日等于现实的 20 分钟。

Minecraft 坐标也没有普遍有效的现实经纬度对应关系。若要把坐标转换成现实地理位置，必须先自行定义映射公式。

## 9. 月相

Forge `1.20.1` 可以从维度类型计算月相：

```java
int moonPhase = level.dimensionType()
        .moonPhase(level.getDayTime());
```

结果为 `0～7`：

```text
0 满月
1 亏凸月
2 下弦月
3 残月
4 新月
5 娥眉月
6 上弦月
7 盈凸月
```

注意：

```java
long dayCount = level.getDayTime() / 24000L;
```

得到的是经过的天数，不是月相。

## 10. 格式化坐标

可以先把坐标格式化成字符串：

```java
BlockPos pos = player.blockPosition();

String posText = "(" +
        pos.getX() + ", " +
        pos.getY() + ", " +
        pos.getZ() + ")";
```

不要这样写：

```java
String posText = Long.toString(pos);
```

因为 `BlockPos` 不是 `long`。

## 11. Component 和自动翻译

`Component` 是 Minecraft 的文本组件。

直接写死文字：

```java
Component.literal("当前群系：平原")
```

这种方式不会自动翻译。

使用翻译键：

```java
Component.translatable("message.fantasy_tavern.horoscope", ...)
```

服务端发送的是翻译键和参数，客户端会根据自身语言显示。

例如：

```java
Component message = Component.translatable(
        "message.fantasy_tavern.horoscope",
        biomeDisplayName,
        timeText,
        moonPhaseName,
        posText
);
```

语言文件中：

```json
"message.fantasy_tavern.horoscope": "----------\n群系：%1$s\n时间：%2$s\n月相：%3$s\n坐标：%4$s\n----------"
```

参数对应关系：

```text
%1$s = biomeDisplayName
%2$s = timeText
%3$s = moonPhaseName
%4$s = posText
```

必须添加玩家可见的文字：

```java
player.displayClientMessage(message, false);
```

第二个参数：

- `false`：显示在聊天栏。
- `true`：显示在动作栏。

只创建 `Component` 不会显示任何内容。

## 12. 推荐完整代码

下面的实现符合当前设计案：

```java
package com.lex_eden.fantasy_tavern.items.renko;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

import java.util.Locale;

public class HoroscopeItem extends Item {
    public HoroscopeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            InteractionHand hand
    ) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            BlockPos pos = player.blockPosition();

            Holder<Biome> biome = level.getBiome(pos);
            Component biomeDisplayName = biome.unwrapKey()
                    .map(key -> Component.translatable(
                            "biome." + key.location().getNamespace()
                                    + "." + key.location().getPath()))
                    .orElse(Component.translatable(
                            "message.fantasy_tavern.unknown_biome"));

            String posText = "(" +
                    pos.getX() + ", " +
                    pos.getY() + ", " +
                    pos.getZ() + ")";

            Component message;

            if (level.dimension() == Level.OVERWORLD) {
                long totalDayTime = level.getDayTime();
                long timeOfDay = totalDayTime % 24000L;

                int hour = (int) ((timeOfDay / 1000L + 6L) % 24L);
                int minute = (int) ((timeOfDay % 1000L) * 60L / 1000L);

                String timeText = String.format(
                        Locale.ROOT,
                        "%02d:%02d",
                        hour,
                        minute
                );

                int moonPhase = level.dimensionType()
                        .moonPhase(totalDayTime);

                Component moonPhaseName = Component.translatable(
                        "moon_phase.fantasy_tavern." + moonPhase);

                message = Component.translatable(
                        "message.fantasy_tavern.horoscope",
                        biomeDisplayName,
                        timeText,
                        moonPhaseName,
                        posText
                );
            } else if (level.dimension() == Level.NETHER) {
                message = Component.translatable(
                        "message.fantasy_tavern.horoscope.innether");
            } else {
                String dimensionName = level.dimension()
                        .location()
                        .toString();

                message = Component.translatable(
                        "message.fantasy_tavern.horoscope.other_dimension",
                        dimensionName,
                        biomeDisplayName,
                        posText
                );
            }

            player.displayClientMessage(message, false);
        }

        return InteractionResultHolder.sidedSuccess(
                stack,
                level.isClientSide
        );
    }
}
```

## 13. 语言文件配置

中文文件：

```text
src/main/resources/assets/fantasy_tavern/lang/zh_cn.json
```

至少需要：

```json
{
  "message.fantasy_tavern.horoscope": "----------\n群系：%1$s\n时间：%2$s\n月相：%3$s\n坐标：%4$s\n----------",
  "message.fantasy_tavern.horoscope.innether": "星盘在下界无法使用。",
  "message.fantasy_tavern.horoscope.other_dimension": "维度：%1$s\n群系：%2$s\n坐标：%3$s",
  "message.fantasy_tavern.unknown_biome": "未知群系",

  "moon_phase.fantasy_tavern.0": "满月",
  "moon_phase.fantasy_tavern.1": "亏凸月",
  "moon_phase.fantasy_tavern.2": "下弦月",
  "moon_phase.fantasy_tavern.3": "残月",
  "moon_phase.fantasy_tavern.4": "新月",
  "moon_phase.fantasy_tavern.5": "娥眉月",
  "moon_phase.fantasy_tavern.6": "上弦月",
  "moon_phase.fantasy_tavern.7": "盈凸月"
}
```

英文文件：

```text
src/main/resources/assets/fantasy_tavern/lang/en_us.json
```

使用完全相同的键：

```json
{
  "message.fantasy_tavern.horoscope": "----------\nBiome: %1$s\nTime: %2$s\nMoon Phase: %3$s\nPosition: %4$s\n----------",
  "message.fantasy_tavern.horoscope.innether": "The horoscope cannot be used in the Nether.",
  "message.fantasy_tavern.horoscope.other_dimension": "Dimension: %1$s\nBiome: %2$s\nPosition: %3$s",
  "message.fantasy_tavern.unknown_biome": "Unknown Biome",

  "moon_phase.fantasy_tavern.0": "Full Moon",
  "moon_phase.fantasy_tavern.1": "Waning Gibbous",
  "moon_phase.fantasy_tavern.2": "Third Quarter",
  "moon_phase.fantasy_tavern.3": "Waning Crescent",
  "moon_phase.fantasy_tavern.4": "New Moon",
  "moon_phase.fantasy_tavern.5": "Waxing Crescent",
  "moon_phase.fantasy_tavern.6": "First Quarter",
  "moon_phase.fantasy_tavern.7": "Waxing Gibbous"
}
```

如果翻译键不存在，英文客户端通常会直接显示键名，例如：

```text
message.fantasy_tavern.horoscope
```

## 14. 以后写类似功能的固定步骤

### 第一步：确定逻辑端

问自己：这个功能只是显示，还是会改变游戏状态？

- 纯显示：客户端或服务端都可以，但只能选择一边发送。
- 效果、掉落、任务、世界修改：必须由服务端决定。

### 第二步：读取原始数据

常见数据接口：

```java
level.dimension()                 // 当前维度
level.getBiome(pos)               // 当前位置的群系
level.getDayTime()                // 世界时间
level.dimensionType().moonPhase() // 月相
player.blockPosition()            // 方块坐标
```

### 第三步：把数据转换成可显示内容

- 注册对象转换成翻译键。
- 数值转换成格式化字符串。
- 坐标按需要的格式拼接。
- 所有固定文字使用翻译键。

### 第四步：发送一次

```java
player.displayClientMessage(message, false);
```

不要在 `if (level.isClientSide)` 和 `if (!level.isClientSide)` 中各发送一次。

### 第五步：返回交互结果

```java
return InteractionResultHolder.sidedSuccess(
        stack,
        level.isClientSide
);
```

## 15. 常见错误

### 只创建了 Component，却没有发送

错误：

```java
Component message = Component.translatable(...);
```

正确：

```java
Component message = Component.translatable(...);
player.displayClientMessage(message, false);
```

### 用 System.out.println 输出给玩家

`System.out.println` 只输出到控制台，不会显示在玩家聊天栏。调试时可以临时使用，但正式功能应使用：

```java
player.displayClientMessage(...);
```

### 把 BlockPos 当作 long

错误：

```java
String posText = Long.toString(pos);
```

正确：

```java
String posText = "(" +
        pos.getX() + ", " +
        pos.getY() + ", " +
        pos.getZ() + ")";
```

### 把累计时间当成一天时间

错误：

```java
long timeText = level.getDayTime();
```

若只需要一天内的时间：

```java
long timeOfDay = level.getDayTime() % 24000L;
```

### 把天数当成月相

错误：

```java
long moonPhase = level.getDayTime() / 24000L;
```

正确：

```java
int moonPhase = level.dimensionType()
        .moonPhase(level.getDayTime());
```

### 导入错误的 Level

错误：

```java
import java.util.logging.Level;
```

正确：

```java
import net.minecraft.world.level.Level;
```

### 客户端和服务端重复发送

如果服务端已经执行：

```java
player.displayClientMessage(message, false);
```

客户端不要再执行一次相同的发送逻辑，否则可能显示两遍。

### 注册 ID 中混入空格或大写字母

Minecraft 的 `ResourceLocation` 路径通常只能使用小写字母、数字和 `/_-.`。

错误：

```java
ITEMS.register("satellite_cafe ", ...);
```

正确：

```java
ITEMS.register("satellite_cafe", ...);
```

### 忘记配置两种语言

中文和英文语言文件必须使用相同的键。只写 `zh_cn.json` 时，英文客户端无法显示中文文本的英文版本。

## 16. 最终检查清单

- [ ] `use(...)` 添加了 `@Override`。
- [ ] 使用了正确的 `net.minecraft.world.level.Level`。
- [ ] 游戏逻辑在服务端执行。
- [ ] 维度判断使用 `level.dimension()`。
- [ ] 群系使用 `level.getBiome(pos)` 获取。
- [ ] 坐标由 `BlockPos` 的 X、Y、Z 组成。
- [ ] 时间按 `24000` tick 换算。
- [ ] 月相使用 `dimensionType().moonPhase(...)`。
- [ ] 固定文字使用 `Component.translatable(...)`。
- [ ] 翻译组件使用了 `displayClientMessage(...)` 发送。
- [ ] 中文和英文语言文件都有对应键。
- [ ] 消息只发送一次。
- [ ] 返回 `InteractionResultHolder.sidedSuccess(...)`。
