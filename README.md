# Elytra Vanishing Player Fix

Stops players from turning invisible while gliding with an elytra, or with anything else that glides like one, such as
the Angel Wings spell from Iron's Spells 'n Spellbooks.

- Minecraft 1.21.1, NeoForge 21.1.x
- Client-side only. Servers don't need it.
- No dependencies, no settings, and no effect on how you fly.

## What causes it

While you glide, Minecraft 1.21.1 turns your model to match your direction of travel using `Math.acos()`. In a straight
glide, rounding can push the number it uses just above 1. `acos()` can't handle that and returns NaN ("not a number"),
so your model isn't drawn for that frame.

In vanilla that is only a flicker. Some animation mods read that rotation and store the bad value, which leaves you
invisible until you rejoin the world. Touch'n Motion 1.0.5 is one example.

## How the mod fixes it

- `PlayerRendererMixin` and `GlideAngle` keep that number in the range `acos()` accepts.
- `BodyRotationGuard` is a safety net. If a player's body or head rotation becomes NaN anyway, it is repaired just
  before that player is drawn.

The mod only touches Minecraft's own code, so it doesn't depend on any version of Touch'n Motion or Entity Model
Features.

## Checking that it works

Glide in a straight line for 15 to 20 seconds without moving the mouse, then search `latest.log` for
`Elytra Vanishing Player Fix`. Each message appears at most once per launch:

| Message | Meaning |
| --- | --- |
| `Corrected a glide angle that would have hidden a player` | The bug happened and was prevented. |
| `Repaired a broken (NaN) body rotation` | Something else broke the rotation and the safety net fixed it. |

## Building

You need Java (JDK 21 is best) and an internet connection the first time. You don't need to install Gradle.

```
cd /d D:\Claude\MKS4\mods\Elytra-Fix
gradlew.bat build
```

The jar is created at `build\libs\elytravanishingplayerfix-neoforge-1.21.1-1.0.0.jar`. To release a new version, change
`mod_version` in `gradle.properties`.

`dist` holds a ready-made test jar built from this same source.

## License

MIT. See `LICENSE`.
