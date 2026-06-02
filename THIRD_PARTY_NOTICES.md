# Third-Party Notices

VoidCraft is released under the MIT License. This file records third-party projects and platform components that are referenced by the source tree or build.

## Minecraft and NeoForge

VoidCraft is a Minecraft NeoForge mod for Minecraft `1.21.11`. Minecraft, NeoForge, ModDevGradle, and their related tooling are separate projects with their own licenses and terms.

- Minecraft: https://www.minecraft.net/
- NeoForge: https://neoforged.net/
- NeoForge documentation: https://docs.neoforged.net/

## Mappings

This project uses Parchment mappings through ModDevGradle. Review the mapping terms before redistributing mapping data or generated sources.

## JEI

The optional JEI recipe viewer integration compiles against the public JEI API artifact from the BlameJared Maven:

```text
mezz.jei:jei-1.21.11-neoforge-api:27.4.0.22
```

- JEI: https://github.com/mezz/JustEnoughItems
- BlameJared Maven: https://maven.blamejared.com/

## NeoForged MDK Template

The project still contains MDK-derived Gradle and metadata structure. The original template license is kept in [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt).

## Assets

The textures, sounds, shaders, language files, recipes, and other resources stored under `src/main/resources` are treated as part of this repository's MIT-licensed source unless a future notice in this file states otherwise.
