# Development Notes

VoidCraft is a NeoForge `1.21.11` mod using Java 21.

## Main Areas

- Main entrypoint: `VoidCraft`
- Client entrypoint: `VoidCraftClient`
- Modules: `Item/custom/ModuleItem`
- Networking: `Network`
- GUI: `Gui`
- Effects and rendering: `ClientCustom`, `Effect`, shader resources
- Assets, lang, recipes, loot, worldgen: `src/main/resources`

## Common Checks

For Java changes:

```bash
./gradlew --offline compileJava
git diff --check
```

For resource changes:

```bash
./gradlew checkResourceJson
```

For release or public metadata changes:

```bash
./gradlew checkOpenSourceReady
```

For larger changes:

```bash
./gradlew --offline build
```

## Notes

- Keep registry names and translation keys stable unless the change requires a migration.
- Prefer NeoForge events, public APIs, or existing hooks before adding a mixin.
- Keep gameplay changes separate from cleanup when possible.
