# Cavern's Delight · 洞穴乐事

[![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-62B47A)](https://www.minecraft.net/)
[![Forge](https://img.shields.io/badge/Forge-47.x-E04E14)](https://files.minecraftforge.net/)
[![Version](https://img.shields.io/badge/version-2.6.0-7A5C9E)](changelog.txt)

A cozy underground and cave culinary expansion for **Minecraft 1.20.1 (Forge)**,
built around **Farmer's Delight**.

## Features

- Cave-themed ingredients, dishes, drinks and comfort food.
- Cooked meals and decorative blocks for building warm underground kitchens.
- Cave kitchen structures that generate in underground biomes.
- An in-game illustrated **Cavern Cookbook** with multi-page guides, bookmarks and
  clickable chapter navigation.
- Bilingual localization (`en_us` and `zh_cn`) with matching item models, textures,
  recipes, tags, sounds and advancement data.

## Requirements

| Dependency | Version |
| --- | --- |
| Minecraft | 1.20.1 |
| Forge | 47+ |
| Farmer's Delight | 1.20.1-1.3.4 or newer |

Farmer's Delight is a mandatory dependency declared in `mods.toml`.

## Installation

1. Install Forge for Minecraft 1.20.1.
2. Place Farmer's Delight and the built `cavernsdelight-<version>.jar` into your
   Minecraft `mods` directory.
3. Launch the game and look for the Cavern's Delight creative tab and cookbook.

## Building from source

Requirements: **JDK 17**. Dependencies are resolved from the Modrinth Maven
repository configured in `build.gradle`.

```bash
./gradlew build
```

On Windows use `gradlew.bat build`. The release jar is written to `build/libs/`.

## Project layout

```text
src/main/java/com/cavernsdelight/          Java sources
src/main/resources/assets/cavernsdelight/ Models, textures, lang, cookbook UI
src/main/resources/data/cavernsdelight/   Recipes, loot, tags, structures
```

Additional upstream Forge MDK build notes are kept in [README.txt](README.txt).
Third-party credits and licensing notices are in [CREDITS.txt](CREDITS.txt) and
[LICENSE.txt](LICENSE.txt); release history is in [changelog.txt](changelog.txt).

## Credits

**Author:** Napstablooky233  
Made together with **Gemini 4 Neon** and **DeepSeek Harness**.
