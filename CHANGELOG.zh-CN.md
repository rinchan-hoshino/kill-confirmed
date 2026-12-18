# 更新日志

## 2.0.5

- **狗牌收纳盒物品图标重绘**：将 `dog_tag_case.png` 重绘为纯正 16×16 Minecraft Jappa 像素风的塔科夫正脸横版深炭灰 EVA 硬壳拉链包，配备环绕金属银色拉链轨与侧边拉链头、防撞压纹、与 `dog_tag.png` 同色系的钢银狗牌徽章及战术红点标识。

## 2.0.4

- **彻底根治与 Lootr 冲突并改用标准战利品注入**：完全删除此前注入 `RandomizableContainer.unpackLootTable` 并通过 `server.execute()` 扫描 `container.getItem()` 的 `LootContainerMixin`（该逻辑会在 Lootr 永不清空 `lootTable` 的箱子上链式递归无限刷出狗牌收纳盒），改为零递归、不触碰 `BlockEntity` 的战利品生成阶段注入：
  - **NeoForge（`1.21.1`、`26.1.2`–`26.4`）与 Forge（`1.20.1`）**：标准 `IGlobalLootModifier`（`DogTagCaseLootModifier`）+ `GLOBAL_LOOT_MODIFIER_SERIALIZERS` 注册 + 标准 `loot_modifiers` 数据包 JSON。
  - **Fabric（`1.20.1`、`1.21.1`、`26.1.2`–`26.4`）**：保持零 Fabric API 依赖，改由 Fabric 专属 `LootTableMixin` 直接在 `LootTable.getRandomItems(LootContext)` 返回列表追加最多 1 个 `dog_tag_case`。
- **自动化验证**：新增 `1.21.1` NeoForge 打包 JAR E2E GameTest 验证 GLM 战利品注入（单次最多 1 个、表过滤、`enable_case_loot` 开关），并在全部 12 目标构建产物中硬断言零 `LootContainerMixin` 残留。

## 2.0.2

- **修复 `1.20.1` Forge `pack.mcmeta`**：仅在 `1.20.1` Forge JAR 中内置 `pack_format: 15` 的 `pack.mcmeta`，消除客户端启动 `ResourcePackInfo` 警告，并在 `scripts/build-matrix.py` 增加构建产物硬断言。
- **新增 Minecraft `26.3` 支持**：新增 `26.3`（`Fabric` 与 `NeoForge`，Java 25）构建目标，扩展至 10 目标全量发布矩阵。

## 1.2.0

- 配置合并为带注释的 `config/kill_confirmed.toml`，统一设置掉落方式、仅玩家击杀、可选函数和 lore。旧 JSON 启动警告一次并忽略，不自动迁移。
- 删除数据包函数标签、scratch storage 进出协议和 `when` 条件，改为可选 function 配合以死者身份解析的原版 score、nbt、selector 文本组件。
- 新狗牌使用金色无斜体本地化名称；默认三行文本为原版死亡信息、坐标与维度、等级与天数。
- 新增 `day`、`weapon` 占位符，内建字段使用短名称，坐标拆为 x/y/z。任一值缺失或解析失败均隐藏整行，解析失败按行号只警告一次。
- 内置 RinLib 2.0，保留旧狗牌快照、待发玩家存档、客户端协议和右键行为。

更早版本见 [English changelog](CHANGELOG.md)。
