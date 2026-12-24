# Pathlighter

Pathlighter is a NeoForge mod for Minecraft 1.21.1 that places torches at your feet as you walk through the dark, so you can keep mining or exploring without stopping to light the way.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.262 or later
- The server needs Pathlighter. It's optional for each player, as [Multiplayer](#multiplayer) explains.

## Features

- **Placement**: You get a torch at your feet whenever the light there is at or below your threshold. Light counts both block light and skylight at the current time of day, so you get torches on the surface at night and none during the day. A torch replaces short grass, ferns, and a single layer of snow, just like one you place by hand.
- **Spacing**: Pathlighter won't place a torch closer than your spacing setting to the last one it placed for you. It only remembers that one torch, and only while you stay in the dimension where it was placed. It doesn't save the position, so it forgets it when you die or log out.
- **Auto-crafting**: When you run out of torches, Pathlighter crafts four more from one coal or charcoal and one stick. It looks in your inventory and your offhand, leaves your coal and stick reserves alone, and only crafts when all four torches fit in your inventory.
- **Sneak to pause**: Sneak and it stops placing torches.
- **Mining tool requirement**: By default it only places torches while you're holding a pickaxe, shovel, axe, or hoe. You can turn that off.
- **Ground blacklist**: It never puts a torch on a block in your blacklist. Glass and ice are on it by default.
- **Build permissions**: It places nothing in adventure or spectator mode, inside spawn protection, or where a land-claim mod refuses the placement. When a placement is refused, the world and your inventory stay as they were.
- **Creative mode**: In creative you don't need to carry torches, and it takes nothing from your inventory.
- **Languages**: English, German, Spanish, French, Japanese, and Chinese.

## Usage

- **Command**: `/pathlighter toggle` turns Pathlighter on or off for you. You don't need to be an operator.
- **Keybinding**: Press **V** to toggle it for yourself. You can rebind the key in Controls.
- **Per-player choice**: Your on/off choice is saved with your player and is kept when you die. If you've never toggled it, you follow the server's `enabledByDefault` setting, even when the server changes it later.

## Configuration

Every player picks their own settings. The server sets the defaults and the limits.

### Player settings

Your settings are in `config/pathlighter-client.toml`. You can change them from the in-game config screen at any time, even while you're connected to a server. Pathlighter sends them to the server when you join and again whenever you change them, and the server keeps them with your player when you die.

| Key | Default | Meaning |
|---|---|---|
| `lightThreshold` | `7` | Places a torch where the light is at or below this level (0-15) |
| `torchSpacing` | `4` | Minimum distance in blocks between a player's torches (1-16) |
| `requireMiningTool` | `true` | Only place torches while holding a pickaxe, shovel, axe, or hoe |
| `pauseWhileSneaking` | `true` | Stop placing torches while sneaking |
| `groundBlacklist` | glass, ice | Blocks torches are never placed on |
| `autoCraft` | `true` | Craft torches from coal or charcoal and sticks when a player runs out |
| `coalReserve` | `0` | Coal and charcoal that auto-crafting always leaves (0-64) |
| `stickReserve` | `0` | Sticks that auto-crafting always leaves (0-64) |

### Server settings

The server settings are in `config/pathlighter-server.toml`, and every world shares that file. If one world needs its own settings, copy the file into that world's `serverconfig/` folder. The in-game config screen can only edit them while you have a single-player world open.

The server file has the same eight player keys, which apply to players who don't have Pathlighter installed. It also has these four keys, which apply to everyone.

| Key | Default | Meaning |
|---|---|---|
| `enabledByDefault` | `true` | Whether Pathlighter is on for players who haven't toggled it themselves |
| `allowAutoCraft` | `true` | When `false`, no player auto-crafts, whatever their own `autoCraft` setting |
| `minimumTorchSpacing` | `1` | Smallest `torchSpacing` a player can use. A player who chooses less gets this spacing (1-16) |
| `enforcedGroundBlacklist` | empty | Blocks torches are never placed on for any player, in addition to each player's own `groundBlacklist` |

## Multiplayer

All of the placement and crafting happens on the server. Players without Pathlighter can join a server that has it and use `/pathlighter toggle`, and they get the server's player settings. If you have Pathlighter and join a server that doesn't, the toggle key tells you it isn't installed there.

Pathlighter checks the block under each player's feet every 5 ticks, so its performance impact scales with the number of players online. At normal server loads, the performance impact is negligible.

## Support

Report a bug or ask for a feature in the [issue tracker](https://github.com/EjafiSoftware/minecraft-pathlighter/issues). [CHANGELOG.md](CHANGELOG.md) lists what changed in each version.

## Development

[AGENTS.md](AGENTS.md) covers the build, the tests, and the source layout. Pathlighter uses Mojang's official mapping names with Parchment parameter names, under the [Mojang License](https://github.com/NeoForged/NeoForm/blob/main/Mojang.md).

## License

Pathlighter is available under the [MIT License](LICENSE).
