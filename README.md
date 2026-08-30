# Chef's Workbench

Chef's Workbench is a Minecraft mod that adds functional kitchen blocks for
cooking, frying, baking, steaming, and boiling food.

Download page: https://www.curseforge.com/minecraft/mc-mods/chefs-workbench

## Features

- **Stove**: cooks food with fuel and can produce a byproduct.
- **Pan**: placed on top of a stove to fry ingredients.
- **Pot**: placed on top of a stove to boil multi-ingredient recipes.
- **Oven**: bakes food in multiple slots. Each oven input slot can hold up to
  one stack of the same item, and larger stacks take longer to finish.
- **Bamboo Steamer**: placed on top of a stove to steam food in separate slots.
- **Counter**: decorative kitchen counter block.

## Supported Versions

This repository contains targets for these Minecraft versions and loaders:

| Minecraft | Loaders |
| --- | --- |
| 1.20.1 | Forge, Fabric |
| 1.21.1 | Forge, Fabric, NeoForge |
| 1.21.11 | Fabric, NeoForge |
| 26.1.2 | Fabric, NeoForge |
| 26.2 | Fabric, NeoForge |

Published downloads may not always match every repository target immediately.
Use the file that matches your exact Minecraft version and mod loader.

## Java Requirements

| Minecraft | Java |
| --- | --- |
| 1.20.1 | Java 17 |
| 1.21.1 | Java 21 |
| 1.21.11 | Java 21 |
| 26.1.2 | Java 25 |
| 26.2 | Java 25 |

## Recipe Viewers

Recipe viewer support is optional. The mod can run without JEI, EMI, or REI.

Current recipe viewer targets:

| Minecraft | Loader | Recipe viewers |
| --- | --- | --- |
| 1.20.1 | Forge, Fabric | JEI, EMI, REI |
| 1.21.1 | Forge | JEI |
| 1.21.1 | Fabric, NeoForge | JEI, EMI, REI |
| 1.21.11 | Fabric, NeoForge | JEI, REI |
| 26.1.2 | Fabric, NeoForge | JEI |
| 26.2 | Fabric, NeoForge | JEI |

## Quilt Compatibility

Fabric builds include Quilt metadata so they can be discovered by Quilt Loader.
Use Quilt Loader with Quilted Fabric API.

Quilt compatibility depends on the exact Minecraft version, Quilt Loader
version, and available API support. If you find a Quilt-specific issue, please
report it with the same details listed in the issue reporting section below.

## Datapack Recipes

Chef's Workbench recipes can be added or replaced with normal Minecraft
datapacks.

Datapack recipe guide:

- [DATAPACK_RECIPES.md](./DATAPACK_RECIPES.md)

Use that guide as the reference for custom recipe JSON. It documents the
runtime datapack format, not the internal development files used by this
repository.

## Reporting Issues

Please report bugs here:

https://github.com/TamKungZ/ChefWorkbench-MinecraftMod/issues

When reporting an issue, include as much of this information as possible:

- Minecraft version
- Mod loader and loader version
- Chef's Workbench version or downloaded file name
- Single-player or server
- Operating system
- Java version
- Installed recipe viewer, if the issue involves recipes
- Other installed mods, or a mod list
- `latest.log` or crash report
- Steps to reproduce the issue
- What you expected to happen
- What actually happened
- Screenshots or video, if useful

For datapack recipe issues, also include:

- The recipe JSON file
- The datapack folder structure or ZIP structure
- Any error shown in the game log
- The Minecraft version the datapack was made for

## License

All rights reserved.

This repository is public for development visibility, issue reporting, and
reference documentation. Reuse, redistribution, or modification is not granted
unless permission is given by the owner.
