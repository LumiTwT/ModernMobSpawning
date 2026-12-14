# Modern Mob Spawning

> **THIS IS HEAVYLY VIBE CODED.** This mod is a one-shot prompt that i told Claude to do. If you have any issues you can fix them yourself because you probably know more than i do.

A Minecraft 1.7.10 Forge mod for GT New Horizons. Hostile mobs only spawn where block light is 0, like in Minecraft 1.18 and newer.

In 1.7.10, hostile mobs can spawn at block light 0 to 7, with lower chances the brighter it is. This mod stops spawns at any block light above 0, so one torch is enough to light up an area. Sky light keeps the vanilla rule, so mobs still spawn outside at night.

## Install
Put the jar from [Releases](https://github.com/LumiTwT/ModernMobSpawning/releases) in the server's `mods` folder. Spawning runs on the server, so players don't need the mod. It works in single player too.

## How it works
The mod listens to Forge's `LivingSpawnEvent.CheckSpawn` and denies the spawn when the mob is an `EntityMob` and the block light at the spawn spot is above 0. It uses the lowest event priority, so other mods can't allow those spawns again. Animals, slimes and other non-`EntityMob` mobs are unchanged.

## Build
Needs a Java 25 JDK. Run `./gradlew build`, and the jar is in `build/libs`.

## Release
Push a tag such as `1.0.0`. The GitHub Actions workflow builds the jar and attaches it to a GitHub release.

## License
MIT, see [LICENSE](LICENSE). You may change, fork and share the mod freely. It comes with no warranty. The build setup comes from the [GTNewHorizons ExampleMod1.7.10](https://github.com/GTNewHorizons/ExampleMod1.7.10) template, which is also MIT.
