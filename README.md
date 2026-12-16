# Airstrike – Fabric 1.21.1

A Minecraft Java mod project for Fabric Loader, targeting Minecraft 1.21.1 and Java 21.

## Items
- Small Airstrike: 15x15 target area
- Medium Airstrike: 25x25 target area
- Large Airstrike: 35x35 target area
- Atomic Bomb: 100x100 target area, stronger in-game cinematic effects

## Gameplay
Right-click an item while aiming at a block (up to 128 blocks away). The target perimeter is marked with red dust particles. A 5-second countdown and bell warning play before the attack.

The bomber flyover is currently represented by glowing paper item entities moving above the target. Replace the paper item with a dedicated custom-rendered aircraft entity/model for a full 3D bomber in a later iteration.

## Build
1. Install a Java 21 JDK.
2. Open this folder in IntelliJ IDEA, or install Gradle.
3. Run `gradle build`.
4. The mod jar is created in `build/libs/`.
5. Install Fabric Loader for Minecraft 1.21.1 and Fabric API, then copy the jar into `.minecraft/mods`.

## Notes
- The bomb effects are fictional Minecraft world effects.
- Large attacks create many vanilla explosions and can cause severe lag or world damage. Back up worlds before testing.
- This source project is supplied as a development starting point and has not been compiled or runtime-tested in this environment.
