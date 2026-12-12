# Elytra Vanishing Player Fix - notes for Claude

Read this before working on the mod. Update it at the end of every session (newest log entry first).

| | |
| --- | --- |
| Status | done, version 1.0.0 |
| Mod id / jar | `elytravanishingplayerfix` / `elytravanishingplayerfix-neoforge-1.21.1-1.0.0.jar` (also in `dist\`) |
| Package | `maplenet2.elytravanishingplayerfix` |
| Side | client only (harmless on a server: the entry point touches no client classes) |
| Installed in | client `mods\` (copied 2026-12-10). Not needed on the server. |
| Targets | Minecraft only: `PlayerRenderer.setupRotations`. No dependency on other mods. |
| Compiled against | NeoForge 21.1.219 |
| Repository | https://github.com/maplenet2/elytra-vanishing-player-fix (public, branch `main`) |

## Problem
Players turn invisible while gliding (elytra, Iron's Spells Angel Wings). In a straight glide, rounding pushes the
value passed to `Math.acos()` just above 1, giving NaN, so the model isn't drawn that frame. Touch'n Motion 1.0.5
(in the pack) stores the NaN rotation, so the player stays invisible until rejoining.

## Fix
- `PlayerRendererMixin` (`@ModifyArg` on the `Math.acos` call, `require = 0`) clamps the cosine via `GlideAngle`.
- `BodyRotationGuard` repairs a NaN body/head rotation just before the player is drawn (safety net).

## Key files
- `ElytraVanishingPlayerFix.java` - entry point, logger
- `GlideAngle.java` - clamp logic
- `BodyRotationGuard.java` - NaN repair
- `mixin/PlayerRendererMixin.java` - the hook

## How to verify
Glide straight 15-20 s without moving the mouse, then search `latest.log` for `Elytra Vanishing Player Fix`:
`Corrected a glide angle...` = bug prevented; `Repaired a broken (NaN) body rotation` = safety net fired.

## Decisions
- `require = 0` on the mixin: if another mod already replaced the `acos` call, skip rather than crash.

## Open issues / next steps
- None.

## Log
- 2026-12-11: put under git and pushed to GitHub (first commit: 1.0.0 source).
- 2026-12-11: moved to `mods\Elytra-Fix` during workspace reorganisation. NOTES.md created.
