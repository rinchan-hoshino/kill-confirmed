# Kill Confirmed

<p align="center">
  <img src="docs/icon.png" alt="Kill Confirmed" width="128" height="128" />
</p>

**Kill Confirmed** drops a fire-resistant **Dog Tag** whenever a player dies — recording how they died, where it happened, and their level — and adds a **108-slot Dog Tag Case** to collect, search, and organize trophies on PvP or survival servers.

![Dog Tag Inscription](docs/screenshots/01-dog-tag-epitaph.png)

## Features

### Dog Tags (`kill_confirmed:dog_tag`)
- **Survives fire & lava**: Enabled by default (`fire_resistant = true`) so lava deaths still leave a recoverable tag behind.
- **Death inscription**: Records the death message, nearest structure or biome with coordinates (`Ancient City · (-412, -48, 860)`), experience level, and world day.
- **Right-click to share**: Right-clicking with a dog tag in hand plays a metallic clink and prints its inscription to chat.
- **Flexible drop rules**: Drop tags on the ground at the death spot (`"death_position"`) or place them directly into the player's respawn inventory (`"respawn_inventory"`), with an optional `player_kills_only` filter and anti-farm cooldown.
- **Custom lore templates**: Customize the tooltip lines in `config/kill_confirmed.toml` using built-in placeholders (`player`, `killer`, `weapon`, `death_message`, `location`, `x`, `y`, `z`, `dimension`, `level`, `day`) or run an optional `mcfunction` on death.

### Dog Tag Case (`kill_confirmed:dog_tag_case`)
- **108-slot scrollable case**: Store a large collection of dog tags in a single item without filling chests.
- **Search, sort & stats**: Filter tags by name or cause of death in the search box, sort in one click (*Newest*, *By Victim*, *By Level*), and check total stored tags plus the most frequent victims on the side summary panel.
- **Auto-pickup & bundle-style controls**: Toggle **Auto-Pickup** inside the case so ground dog tags go straight into your carried case when walked over, or right-click tags onto the case in any inventory screen to insert and pop them quickly.
- **How to get one** *(all toggleable)*:
  - **Crafting**: Name Tag in the center, Iron Ingots top/bottom, Leather left/right, Iron Nuggets in the corners.
  - **Dungeon loot**: Found occasionally in Ancient Cities, Strongholds, Bastion Remnants, Mineshafts, and Woodland Mansions.
  - **Wandering Trader**: Rare trade for 20 Emeralds.

![Dog Tag Case](docs/screenshots/02-dog-tag-case.png)

## Configuration

Edit in-game via **Mod Menu** (Fabric) or **Mods → Config** (Forge / NeoForge), or edit `config/kill_confirmed.toml`:

```toml
drop = "death_position"           # "death_position" or "respawn_inventory"
player_kills_only = false
fire_resistant = true
cooldown_seconds = 0
enable_dog_tag_case_recipe = true
enable_case_loot = true
enable_wanderer_trade = true
function = ""
```

## Supported Versions

Standalone JAR with no external library dependencies (no Fabric API required).

| Minecraft | Loaders | Java |
| --- | --- | --- |
| `1.20.1` | Fabric, Forge | 17 |
| `1.21.1` | Fabric, NeoForge | 21 |
| `26.1.2` | Fabric, NeoForge | 25 |
| `26.2` | Fabric, NeoForge | 25 |
| `26.3` | Fabric, NeoForge | 25 |

## Building

```bash
./scripts/setup-hooks.sh
./scripts/verify.sh [--container]
```

## License

[GPL-3.0-only](LICENSE)
