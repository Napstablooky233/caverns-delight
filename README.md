<p align="center">
  <img src="src/main/resources/cavernsdelight_logo.png" width="192" alt="Cavern's Delight · 洞穴乐事 Logo">
</p>

<h1 align="center">Cavern's Delight · 洞穴乐事</h1>

## 版本下载 / Downloads

按游戏版本选一行，进入发布页下载 **Assets** 里的 `.jar`。洞穴乐事只需要农夫乐事。想加入酒馆、酿酒和奶酪，可选装同一行的洞穴豪饮及饮酒作乐。

Choose one row and download the JARs under **Assets**. Cavern’s Delight requires Farmer’s Delight. Cavern’s Brewin’ requires all three other mods in the same row.

| Minecraft | Loader | Java | Farmer’s Delight | Brewin’ And Chewin’ | Cavern’s Delight | Cavern’s Brewin’ |
| --- | --- | --- | --- | --- | --- | --- |
| 1.21.1 | NeoForge 21.1.268 | 21 | 1.3.4 | 4.5.0 | [洞穴乐事 2.6.0](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0-mc1.21.1-neoforge) | [洞穴豪饮 1.4.0](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0-mc1.21.1-neoforge) |
| 1.20.1 | Forge 47.x | 17 | 1.20.1-1.3.4 | 1.20.1-3.2.1 | [洞穴乐事 2.6.0](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0) | [洞穴豪饮 1.4.0](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0) |
| 1.19.2 | Forge 43.5.0 | 17 | 1.19.2-1.2.4 | 1.19-2.0 | [洞穴乐事 2.6.0](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0-mc1.19.2-forge) | [洞穴豪饮 1.4.0](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0-mc1.19.2-forge) |

> `main` 和下方开发说明对应 1.20.1。其他版本的源码和编译说明请查看对应发布标签。<br>
> The `main` branch and the instructions below target 1.20.1. For other versions, use the source and build instructions at the matching release tag.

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
