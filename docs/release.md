# Release Checklist

Before publishing:

- Confirm `mod_version`, `mod_license`, and `mod_authors` in `gradle.properties`.
- Confirm README versions match Minecraft `1.21.11` and NeoForge `21.11.42`.
- Update `CHANGELOG.md`.
- Check third-party notes in `THIRD_PARTY_NOTICES.md`.

Run:

```bash
./gradlew checkResourceJson
./gradlew checkOpenSourceReady
./gradlew --offline build
git diff --check
```

Use the jar from `build/libs/`.

Do not publish run folders, Gradle caches, logs, local configs, or private export files.
