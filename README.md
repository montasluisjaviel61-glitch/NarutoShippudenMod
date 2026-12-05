# Naruto Shippuden Mod

Forge mod for **Minecraft Java 1.20.1** (Forge 47.2.x, Java 17).

## Build
This repository is built automatically with GitHub Actions. Open the **Actions** tab, select **Build Naruto Shippuden Mod**, and download the `narutoshippuden-jar` artifact from a successful run.

For a local build, install JDK 17 and Gradle 8.8, then run:

```bash
gradle build
```

The resulting mod jar is in `build/libs/`.

## Current implementation (0.1.0)
- Forge mod registration and a dedicated Shinobi creative tab.
- Kunai, shuriken, and five village scroll items.
- Spanish item names and basic item models using vanilla textures.
- `/naruto ayuda` and `/naruto aldeas` commands.

**Important:** the listed village coordinates are guide markers only. This first milestone does not yet generate villages, structures, NPCs, quests, jutsu, chakra, tailed beasts, or anime character models.

## Roadmap
1. Konoha structures and village world generation.
2. Chakra resource, jutsu learning, and Ñ-bound jutsu screen.
3. The Five Great Villages and smaller hidden villages.
4. Clans, dojutsu, elemental techniques, summons, and transformations.
5. NPCs, missions, Akatsuki, and tailed-beast boss encounters.
6. Performance and multiplayer compatibility testing.

The project is an unofficial fan-made Minecraft mod and is not affiliated with the Naruto rights holders.
