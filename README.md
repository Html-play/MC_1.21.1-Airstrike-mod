# Airstrike Mod – Minecraft Java 1.21.1 / Fabric

## Features
- Small, medium and large airstrike items; atomic bomb.
- Right-click while aiming at a block (up to 128 blocks away).
- Red particle ring marks the target.
- Five-second countdown with bell warning and action-bar messages.
- A visible bomber sprite flies across the target.
- Explosion and smoke particles; atomic bomb has a larger blast and extra smoke.
- Four crafting recipes and German/English item names.

## Crafting ingredients
- Small: iron ingots + redstone + paper + TNT.
- Medium: gold ingots + iron ingots + paper + TNT.
- Large: diamonds + iron ingots + paper + TNT.
- Atomic: netherite ingots + ender eyes + diamonds + TNT.

## Build on GitHub
Upload the contents of this folder to the root of your repository. GitHub Actions
will build the mod on pushes or via Actions > Build Airstrike Mod > Run workflow.
Download the `Airstrike-Mod` artifact and use `airstrike-1.3.0.jar` (not the
`-sources.jar`). Requires Java 21, Fabric Loader for Minecraft 1.21.1 and Fabric API.

## Important
The bomb sizes are represented by increasing vanilla explosion strength; the
resulting crater is approximate, not a mathematically exact square. Back up worlds
before testing. The bomber is rendered as a custom item sprite carried by a moving
item entity, not a fully modeled 3D aircraft.


## Version 1.4 model update
Custom pixel-art textures are included for all strike items and a low-poly 3D
item model is included for the bomber plane and atomic bomb. The moving bomber
is still an item entity using the 3D item model; it is not a custom animated
mob/entity model. The strike radius is an approximate vanilla explosion effect,
not a guaranteed exact square area.
