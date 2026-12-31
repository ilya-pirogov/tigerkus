# Decisions

Newest first. Each entry says who decided, why, and what it costs.

## 2026-12-30: version 2.0.0

### Which versions the mod is built for
Ilya chose five Minecraft versions: 1.20.1 for Fabric and Forge, and 1.21.1, 1.21.11, 26.1.2 and 26.4.1 for Fabric
and NeoForge. They were the versions with the most mods on Modrinth that day, plus the newest release. Forge is
built for 1.20.1 only, where most mods still use it; later versions of the game moved to NeoForge.

### Behaviour is that of version 1.8
Ilya decided that 2.0.0 does what 1.8 did (branch `1.19.4`): the list of players, mobs that neither target nor
approach them, the attacker thrown back, the three commands, the same config file. The file 1.9.3 on CurseForge
(NeoForge only, no commands, no repulsion) is not the reference. Nothing new was added.

Two defects of 1.8 are gone as a result of the rewrite: `/tigerkus reload` now reads the file again (it did nothing),
and the commands survive the game's `/reload` (they were registered once at server start).

### Mobs that choose a target through their brain
In 1.8 piglins, piglin brutes, hoglins and zoglins still ran at a listed player, and so did the breezes, creakings
and wardens of later versions: they keep their target in a memory of their brain and never call `Mob.setTarget`,
the method the mod stops. Only repulsion protected the player. Ilya decided that 2.0.0 stops them as well, on
condition that it works on all five versions. `BrainMixin`, one class for every version, cancels a write of that
memory when the value is a listed player. Price: about 20 points of complexity and one comparison on every memory
write of every mob with a brain.

### No libraries
Ilya decided to drop Architectury API and Cloth Config, so the jar is the only file to install. Price: the settings
screen in the Forge mod list is gone; the settings stay in `config/tigerkus.json5`.

The file is read with Gson, which ships with the game, and written from a template in the format 1.8 wrote. Claude
chose this over bundling 1.8's parser (Jankson): one more dependency for a file of seven values. Price: Gson is
stricter with hand edits. A comma after the last UUID is tolerated; a comma after the last value of a section, a
missing comma or a value of the wrong type make the whole file broken, where 1.8 loaded it. A broken file is
reported in the log and left alone; at start the defaults are then in use, and the next `add` or `remove` writes
them over it, as in 1.8. Open for Ilya: bundle Jankson to read everything 1.8 read.

### One branch, a folder per Minecraft version
Ilya decided that `main` holds every version: the shared code once in `src/`, and in `versions/<minecraft>/` only
the version numbers and the classes that a change in the game forces. A new version of the game is a copy of the
nearest folder. Branches `1.12.2`, `1.16` and `1.19.4` stay as an archive.

The mod hooks into the game with Mixins into the game's own classes instead of loader events, so the same code runs
on Fabric, Forge and NeoForge; a loader's own code is its entry point. Three classes differ between versions:
`PlayerMixin` (the damage method was renamed in 1.21.2), `CommandsMixin` (26.4 builds the command tree in another
place) and `CommandCompat` (permissions and player arguments changed type in 1.21.11 and again in 26.4).

### The mod loads in single-player on Fabric too
Ilya decided that Fabric behaves like the other loaders: the mod loads on a server and in a single-player game.
1.8 was marked server-only there.

### No minimum loader build
Claude decided that the metadata names the Minecraft version and no minimum build of the loader. A jar that demands
the build it was compiled against refuses to load in modpacks that stay on the loader they shipped with, and the mod
uses nothing of a loader but its entry point and config directory.

### Version number and file names
Ilya chose 2.0.0, one number for every Minecraft version and loader (the newest file on CurseForge was 1.9.3), and
the file name `tigerkus-<loader>-<minecraft>-<mod version>.jar`. A fix is 2.0.1; a new Minecraft version is 2.1.0.

### Build
Claude chose Architectury Loom as the only build plugin, pinned to 1.17.495, with one Gradle build per folder in
`versions/`. JDK 25 builds every version; each is compiled for the Java its Minecraft version runs on (17, 21, 25).
The GitHub build takes its list of versions from the folders, so a new folder needs no change to the workflow.

### Releases
Ilya decided that GitHub builds everything and that files reach CurseForge by hand. Pushing a tag `v<version>`
builds all versions and publishes a GitHub release with the jars and the list of commits. The first release, 2.0.0,
was prepared as a draft for Ilya to publish.

### Logo
Ilya supplied the picture. Claude cropped it to a square around the emblem and kept the dirt background: cut out,
the round emblem loses its frame on the dark backgrounds of mod lists.
