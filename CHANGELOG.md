# Changelog

## [2.0.2]

### Fixed
- Auto-crafted torches no longer stack onto torches you've renamed.
- The server refuses player settings outside their allowed ranges, so a modified client can't get free torches with a negative reserve.
- Pathlighter's logo loads in the mod list.

### Changed
- Pathlighter is available under the MIT License.

## [2.0.1]

### Changed
- Nothing changes in game. This release only updates the build tooling.

## [2.0.0]

### Upgrading from 1.0.x

The settings moved out of `config/pathlighter-common.toml` into two files, and I renamed most of the keys. Your own settings are in `config/pathlighter-client.toml`. The server's limits, and its defaults for players without Pathlighter, are in `config/pathlighter-server.toml`. Pathlighter ignores the old file, so copy over any values you changed.

| 1.0.x key | 2.0.0 key |
|---|---|
| `enabled` | none (each player toggles for themselves, and `enabledByDefault` sets the starting state) |
| `enableAutoCraft` | `autoCraft` |
| `maxCoalUseLimit` | `coalReserve` |
| `maxStickUseLimit` | `stickReserve` |
| `maxTorchesLimit` | none (auto-crafting makes one batch of four torches at a time) |
| `minLightLevel` | `lightThreshold` (default is now 7, which also lights the open surface at night) |
| `blockBlacklist` | `groundBlacklist` |
| `requireMiningTool` | `requireMiningTool` |
| `disableWhileSneaking` | `pauseWhileSneaking` |
| `placementDistance` | `torchSpacing` |

`/pathlighter toggle` and the toggle key now switch Pathlighter for you alone, not for the whole server. If you had the mod switched off in 1.0.x, it starts on in 2.0.0 and you need to toggle it again.

### Changed
- You choose your own placement and crafting settings. A server can still turn off auto-crafting, set a minimum torch spacing, and enforce a ground blacklist for everyone.
- Torches replace short grass, ferns, and single snow layers, and they can go on soul sand and mud.
- Auto-crafting uses coal, charcoal, and sticks from your offhand.
- When a land-claim mod refuses a placement, the torch no longer flickers in the world and you no longer lose coal and sticks.
- Nothing is placed above the build height, or while you're dead or riding a mount.
- Creative players get torches without carrying any.
- Hoes count as mining tools again.
- Placed torches trigger sculk sensors, the placed-block advancement criterion, and the torch "used" statistic.
- Holding the toggle key toggles once.
