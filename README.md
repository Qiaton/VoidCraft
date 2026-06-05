# VoidCraft

[![Build](https://github.com/Qiaton/VoidCraft/actions/workflows/build.yml/badge.svg)](https://github.com/Qiaton/VoidCraft/actions/workflows/build.yml)
![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-brightgreen)
![NeoForge](https://img.shields.io/badge/NeoForge-21.11.42-orange)
![License](https://img.shields.io/badge/License-MIT-blue)

VoidCraft is a Minecraft mod about void energy, phase watches, module skills, and the Phase Shallows dimension.

Players collect void materials, build a void energy network, install modules into a Phase Watch, and use those modules for movement, combat, recovery, rifts, turrets, teleportation, and world travel.

## Features

- Void energy materials, machines, storage, chargers, and conversion.
- Phase Watches with module slots and energy cores.
- Module skills for void state, recovery, dash, blink, teleportation, phase turrets, rifts, and world travel.
- Module modifiers that tune cooldown, speed, active duration, and other module behavior.
- Phase Shallows dimension with phase transition visuals and overworld projection.
- Utility blocks such as the Coordinate Designator, Chunk Mapper, and Void Energy Converter.

## Requirements

- Minecraft `1.21.11`
- NeoForge `21.11.42`
- Java `21`

## Build

```bash
./gradlew build
```

The built jar is written under `build/libs/`.

For development:

```bash
./gradlew runClient
```

## Useful Checks

```bash
./gradlew checkResourceJson
./gradlew checkOpenSourceReady
git diff --check
```

## Documentation

- Chinese guide: [docs/zh_cn.md](docs/zh_cn.md)
- Development notes: [docs/development.md](docs/development.md)
- Release checklist: [docs/release.md](docs/release.md)
- Third-party notices: [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)

## Contributing

Issues and pull requests are welcome. Please keep changes focused and update both English and Simplified Chinese language files when changing player-facing text.

## License

VoidCraft is released under the [MIT License](LICENSE).
