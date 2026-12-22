# Cavern's Delight · 洞穴乐事 2.6.0

[下载 / Download](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0-mc1.19.2-forge) · [所有版本 / All releases](https://github.com/Napstablooky233/caverns-delight/releases)

**Minecraft 1.19.2 · Forge 43.5.0 · Java 17**

采集洞穴蘑菇、大蒜和山葵，在农夫乐事的砧板上切配，用厨锅煮一顿矿工火锅。探索新生成的矿洞时，还能寻找地下厨房遗迹。

## 下载安装

1. 1.19.2 请使用 Forge，勿混入 1.20.1 或 NeoForge 文件。
2. 下载以下配套版本（测试组合）  
   [Farmer’s Delight / 农夫乐事 1.19.2-1.2.4](https://www.curseforge.com/minecraft/mc-mods/farmers-delight/files/5051241)
3. 在下方 **Assets** 下载 `cavernsdelight-2.6.0+1.19.2-forge.jar`，与前置 JAR 一起放进该实例的 `mods` 文件夹。联机时客户端和服务端使用相同版本，每个模组只保留一份。`Source code` 压缩包仅供开发使用。

## 第一次游玩

用刀在砧板上切一份荧光浆果，再把**荧光浆果片和一本普通书**无序合成**洞穴食谱手札**。点击目录中的图标即可查看种植方法和配方。

仅需农夫乐事。想酿酒、熟成奶酪或探索酒馆，可另装[洞穴豪饮 1.19.2 版](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0-mc1.19.2-forge)及其前置。

新结构只会在新生成的区块中出现。使用已有存档前请备份，避免用旧版游戏打开新版存档。

## English

Install **Forge 43.5.0** for Minecraft **1.19.2** with Java **17**. Download the JAR under **Assets** and the required mods linked in step 2. Put one copy of each in `mods` on both client and server. Back up existing worlds before changing versions.

Gather cave ingredients, cook a miner’s hotpot and look for underground kitchens in new chunks. Slice glow berries with a knife on a cutting board, then combine the slices with a book to craft the **Spelunker’s Cookbook**. Only Farmer’s Delight is required. [Cavern’s Brewin’](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0-mc1.19.2-forge) is optional.

## 验证范围 / Test coverage

两款拓展与前置一起通过服务端 GameTest，共加载 112 个配方和 19 个结构模板，五种村庄房屋池均已接入酒馆。尚未实测客户端界面或新区块自然生成。

The server GameTest loaded 112 recipes and 19 structure templates across both add-ons and registered taverns in all five village pools. Client screens and natural generation in new chunks remain unverified.

## Build from source

Use JDK 17. Run `./gradlew build` (Windows `gradlew.bat build`) from the repository root. The JAR is written to `cavernsdelight/build/libs/`.
