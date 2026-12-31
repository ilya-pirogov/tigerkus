# Tiger Kus'

![Tiger Kus'](https://raw.githubusercontent.com/ilya-pirogov/tigerkus/main/docs/logo.png)

This mod was created for my friend who enjoys playing on peaceful difficulty. With this mod, we can play together
on a server with mobs without any hassle: mobs leave the chosen players alone and still attack everyone else.

## Features

- **Player-specific.** The mod only affects the players you put on its list, the Tigers.
- **Mobs ignore Tigers.** Hostile mobs do not pick a Tiger as their target.
- **Avoiding.** Hostile mobs run away from Tigers, like creepers do from cats. You can set the distance and the
  speeds, or switch it off.
- **Repulsion.** Any living entity that still tries to hurt a Tiger does no damage and is thrown back instead. You
  can set the strength, or switch it off.
- **Server-side.** Install it on the server, or in your own game for single-player. Players who join a server do
  not need it.
- **No dependencies.** One file, no libraries.

## Commands

All commands need operator permission level 2.

| Command | What it does |
|---|---|
| `/tigerkus add <player>` | Adds a player to the list |
| `/tigerkus remove <player>` | Removes a player from the list |
| `/tigerkus reload` | Reads the config file again |

## Config

`config/tigerkus.json5`, created on the first start:

```json5
{
	"avoiding": {
		// If true, mobs will avoid players at all costs. Like creepers do with cats and ocelots.
		"enabled": true,
		// Maximum distance at which mobs will avoid players.
		"maxDist": 8.0,
		// Walk speed modifier for far away mobs.
		"walkSpeedModifier": 1.2,
		// Sprint speed modifier for close mobs.
		"sprintSpeedModifier": 1.4
	},
	"repulsion": {
		// If true, player will repel any living entities that are trying to hurt Tiger (e.g. Slimes).
		"enabled": true,
		// Repulsion strength.
		"strength": 2.0
	},
	// UUIDs of Tigers who can bite!
	"uuids": []
}
```

After editing the file by hand, run `/tigerkus reload`: the mod writes the file again at every start and on every
`add` and `remove`, from the settings it has loaded. Distance and speeds apply to mobs that appear after the reload.

## Known issues

- Mobs that hop, fly or sit still do not run away: slimes, magma cubes, phantoms, ghasts, vexes, shulkers. They do
  not target a Tiger either, and repulsion works on them.
- A mob that was already attacking a player when the player is added to the list keeps that target for a while. It
  does no damage, as long as repulsion is enabled.
- A warden that is angry at a Tiger, for example after the Tiger hit it, does not attack but roars every few seconds.

## Versions

| Minecraft | Loaders | Java |
|---|---|---|
| 26.4.1 | Fabric, NeoForge | 25 |
| 26.1.2 | Fabric, NeoForge | 25 |
| 1.21.11 | Fabric, NeoForge | 21 |
| 1.21.1 | Fabric, NeoForge | 21 |
| 1.20.1 | Fabric, Forge | 17 |

Java is the version that Minecraft version itself needs. Files are named
`tigerkus-<loader>-<minecraft>-<mod version>.jar`. The older files for 1.19.2, 1.16, 1.14 and 1.12 stay available
and are no longer updated.

## Building

Each folder in `versions/` is a Gradle build of its own for one Minecraft version; `src/` holds the code they
share. Build with JDK 25, which builds every version:

```
./gradlew -p versions/1.21.1 build
```

The jars appear in `versions/1.21.1/<loader>/build/libs/`. To add a Minecraft version, copy the folder of the
nearest one, set the versions in its `gradle.properties`, build, and adjust its three classes until it does. Then
start a server with the jar: a hook that no longer fits the game stops it at start, not at build time. The mod's
own version is in `gradle/loader-project.gradle`; pushing a tag `v<version>` publishes a release.

This mod is licensed under the [MIT license](https://github.com/ilya-pirogov/tigerkus/blob/main/LICENSE).
