# Tasks

## Open

- Decide whether to bundle the config parser of 1.8 (Jankson), so that every file 1.8 read still loads. See "No
  libraries" in [decisions.md](decisions.md).
- Not checked by any run: how the mod list shows the icon and the description, a listed player in spectator mode,
  damage from a distance such as arrows, other mods installed alongside.
- Decide whether a warden may stay angry at a listed player. It no longer attacks one, but roars every few seconds
  after the player hit it. A second mixin that stops its anger was measured on 1.20.1 Forge and 26.4.1 Fabric
  (no roars, an unlisted player is still attacked) and is not in the code: about 8 points of complexity.
- Loader builds older than the newest were tried on 1.20.1 and 1.21.1 only.

## Done

- Mobs with a brain (piglins, hoglins, breezes, wardens and others) no longer attack listed players
  (49e674f, 2026-12-30)
- Config file: a broken file is reported and left alone, a file that cannot be written no longer fails the
  commands, `/tigerkus reload` says when it failed (d386a43, 2026-12-30)
- README that doubles as the CurseForge description, square logo in `docs/logo.png` (e6d0b3d, 2026-12-30)
- GitHub builds every version on each change and publishes a release for a tag `v<version>` (601f029, 2026-12-30)
- One codebase for Minecraft 1.20.1, 1.21.1, 1.21.11, 26.1.2 and 26.4.1 on Fabric, Forge and NeoForge, without
  libraries; version 2.0.0; file names `tigerkus-<loader>-<minecraft>-<version>.jar` (d8850ad, 2026-12-30)
- Archive branch `1.19.4`: the Fabric build of 1.8 did not start the mod; its entry point is declared
  (9246489, 2026-12-30)
- Branches: `main` is the default branch, `master` became `1.12.2`, the draft branch `1.20.2` is deleted
  (2026-12-30)
