# AGENTS.md

This file guides coding agents working in this repository.

## Project

**Pathlighter** is a NeoForge mod for Minecraft 1.21.1 with the mod ID `pathlighter`. It places torches at a player's feet as they walk through the dark. The server does all of the placement and crafting, and its payloads are optional, so a player without the mod can join a server that has it. The Minecraft and NeoForge versions are in `gradle.properties`, and the NeoForge API reference for this version is [docs.neoforged.net/docs/1.21.1](https://docs.neoforged.net/docs/1.21.1/). [README.md](README.md) describes the features, the settings, and their defaults.

## Commands

| Command | What it does |
|---|---|
| `./gradlew build` | Spotless check with palantir-java-format, compile under Error Prone with NullAway at error severity, PMD and CPD over every source set, unit tests, and the jar in `build/libs/` |
| `./gradlew runGameTestServer` | Runs every GameTest in the `pathlighter` namespace and exits |
| `./gradlew runData` | Regenerates `src/generated/resources/` |
| `./gradlew spotlessApply` | Formats every Java source set |
| `./gradlew runClient`, `./gradlew runServer` | Dev runs. Both load the `gameTest` source set and enable the `pathlighter` GameTest namespace, so `/test` works in them. |

**The gate** is `./gradlew runData` with `git status --porcelain` printing nothing, then `./gradlew build`, then `./gradlew runGameTestServer`, and all of them must pass before work is done. CI (`.github/workflows/build.yml`) runs the same steps through the shared `mod-gate.yml` workflow. CI also runs CodeQL through `mod-codeql.yml` on pushes to `main`, and skips changes that touch only markdown. Dependabot (`.github/dependabot.yml`) opens monthly grouped updates for Gradle and GitHub Actions.

### Build configuration

`build.gradle` applies only the `com.ejafi.neoforge-mod` convention plugin from [EjafiSoftware/minecraft-build](https://github.com/EjafiSoftware/minecraft-build), which owns the source sets, runs, tool and library versions, and the `neoforge.mods.toml` expansion. Its README describes what the plugin configures and the GitHub Packages token Gradle needs to download it. A build change that every mod should get belongs in that repo, and this repo picks it up by moving the plugin version in `build.gradle` and the workflow refs in `build.yml` to the new tag.

The dev runs need JDK 21. `gradle/gradle-daemon-jvm.properties` pins the Gradle daemon to JDK 21, and Gradle downloads one from the URLs in that file when none is installed. Each run uses `runs/<run name>` as its game directory.

### Releases

Pushing a tag that equals `mod_version`, such as `2.1.0`, on a commit in `main` runs the gate, then publishes a GitHub release titled with the version. The release contains `pathlighter-<version>.jar` and the `## [<version>]` section of `CHANGELOG.md`. A second job then uploads the same jar and notes to the CurseForge project in the `CURSE_PROJECT_ID` repository variable, using the `CURSE_API_TOKEN` organization secret. The release job fails without publishing when the tag doesn't match `mod_version`, the commit isn't in `main`, or the changelog doesn't have a section for the version.

## Source layout

Packages under `com.ejafi` are named for features.

| Package | Contents |
|---|---|
| `com.ejafi` | `Pathlighter`, the `@Mod` entry point that calls each feature's `register(IEventBus)`, and `Config`, the client and server config specs |
| `client` | `PathlighterClient`, the client-only entry point, which registers the client config and the config screen |
| `placement` | `TorchPlacementHandler` reads the world every 5 player ticks and applies the result. `TorchPlanner` makes the decision from a `Walker` and a `Spot`, without a level. |
| `supply` | `TorchSupply` finds and takes a torch from an inventory, and `TorchCrafter` crafts a batch when there isn't one |
| `preference` | A player's own settings: the config values, the payload and codec, and `PreferenceLimiter`, which applies the server's limits. `preference.client` sends them on login and on config reload. |
| `toggle` | The per-player switch, its command, and its payload. `toggle.client` holds the key mapping. |

The `datagen` source set generates the language files. Test data builders are in `testFixtures`, unit tests in `test`, and tests that need a running server in `gameTest`.

## How it works

- A player's preferences and on/off switch are data attachments that are saved and copied on death. The last torch's position is an attachment that isn't saved.
- `Preferences.CODEC` reads both the network payload and the saved attachment, and rejects a number outside its config range. The ranges are constants in `PreferenceValues`, so the config and the codec share them.
- A placement goes through `EventHooks.onBlockPlace`, so a land-claim mod can refuse it. The torch is taken from the inventory only after the placement is confirmed.
- Only plain torches merge with a crafted batch. A renamed stack is left alone.

## Coding standards

Code follows the frie skills `frie-core:engineering-patterns`, `frie-java:standards`, `frie-gamedev:standards`, and `frie-neoforge:standards`. Only the repo-specific facts below are recorded here.

- The mod doesn't have an `api` package.
- A new language key needs a translation for every language in `Translation`.
