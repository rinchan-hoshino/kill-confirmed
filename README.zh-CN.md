# Kill Confirmed

<p align="center">
  <img src="docs/icon.png" alt="Kill Confirmed" width="128" height="128" />
</p>

**Kill Confirmed** 会在玩家死亡时掉落一枚默认防火防岩浆的**狗牌**（记录死因、所在遗迹或群系坐标、等级与世界天数），并提供可收纳 **108 枚狗牌的狗牌收纳盒**，适合生存纪念或多人对战收集。

![狗牌铭文预览](docs/screenshots/01-dog-tag-epitaph.png)

## 主要功能

### 狗牌（`kill_confirmed:dog_tag`）
- **防火防岩浆**：默认开启（`fire_resistant = true`），掉进岩浆死亡也能把狗牌捡回来。
- **自动识别遗迹地标**：自动写入原版死亡信息、死亡点的结构名或生物群系与坐标（如远古城市、下界要塞）、角色等级与世界天数。
- **右键展示**：手持狗牌右键可伴随金属牌碰撞声将完整铭文发送到聊天栏。
- **防刷冷却与掉落方式**：支持掉落在死亡原地或直接放入复活背包，支持仅玩家击杀掉落（`player_kills_only`）和单人冷却时间（`cooldown_seconds`）。
- **自定义铭文与函数钩子**：支持 `player`、`killer`、`weapon`、`death_message`、`location`、`x`、`y`、`z`、`dimension`、`level`、`day` 占位符及死亡触发 `mcfunction`。

### 狗牌收纳盒（`kill_confirmed:dog_tag_case`）
- **108 格滚动收纳**：单个物品即可存放最多 108 枚狗牌，不再塞满箱子。
- **实时搜索、排序与阵亡统计**：支持按关键词筛选高亮、一键切换排序（最新 / 按死者 / 按等级），右侧铭牌自动汇总高频上榜名单。
- **自动拾取与收纳袋式交互**：盒内开启自动拾取后，走过地面的狗牌会自动收进随身收纳盒；在背包界面也可以像收纳袋一样直接用狗牌右键塞入或取出。
- **获取方式**（均可单独开关）：工作台合成（命名牌 + 铁锭 + 皮革 + 铁粒）、遗迹宝箱战利品（远古城市、要塞、猪灵堡垒、废弃矿井、林地府邸）、流浪商人稀有交易。

![狗牌收纳盒界面](docs/screenshots/02-dog-tag-case.png)

## 配置

可通过游戏内 **Mod Menu**（Fabric）或 **模组列表 → 配置**（Forge / NeoForge）直接调整，或编辑 `config/kill_confirmed.toml`：

```toml
drop = "death_position"           # "death_position"（掉在原地）或 "respawn_inventory"（复活进背包）
player_kills_only = false
fire_resistant = true
cooldown_seconds = 0
enable_dog_tag_case_recipe = true
enable_case_loot = true
enable_wanderer_trade = true
function = ""
```

## 支持版本

单 JAR 独立运行，无需任何前置库（Fabric 亦无需 Fabric API）。

- **Minecraft**：`1.20.1`、`1.21.1`、`26.1.2`、`26.2`、`26.3`
- **加载器**：Fabric、Forge（1.20.1）、NeoForge（1.21.1+）

## 下载

- [Modrinth](https://modrinth.com/mod/kill-confirmed)
- [GitHub Releases](https://github.com/rinchan-hoshino/kill-confirmed/releases)
