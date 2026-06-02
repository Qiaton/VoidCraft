# Release Checklist

Use this checklist before publishing a VoidCraft release on GitHub, Modrinth, CurseForge, or a modpack page.

## Before Building

- Confirm `gradle.properties` has the intended `mod_version`, `mod_license`, and `mod_authors`.
- Confirm the README target versions match Minecraft `1.21.11` and NeoForge `21.11.42`.
- Confirm `CHANGELOG.md` has release notes for the version being published.
- Confirm Minecraft, NeoForge, ModDevGradle, JEI, and mapping versions were not changed by accident.
- Confirm any third-party asset or library note is recorded in `THIRD_PARTY_NOTICES.md`.
- Confirm `memory/` notes do not contain private machine paths or unpublished secrets.

## Validation

Run:

```bash
./gradlew checkResourceJson
./gradlew checkOpenSourceReady
./gradlew --offline compileJava
./gradlew --offline build
git diff --check
```

If a new public dependency was added and offline mode fails because the dependency is not cached, run one online build first:

```bash
./gradlew build
```

Then repeat the offline build.

`./gradlew reportSourceHotspots` is useful for maintenance planning, but it is not a release gate.

## Release Artifacts

- Use the jar from `build/libs`.
- Do not upload dev run folders, Gradle caches, logs, local config, or backups.
- Include the target Minecraft and NeoForge versions in the release notes.
- Mention gameplay, networking, recipe, resource, and compatibility changes separately.

## After Publishing

- Check the uploaded jar loads in a clean NeoForge `1.21.11` profile.
- Keep the release notes linked from the GitHub release page.
- If a release is broken, publish a follow-up patch instead of replacing files silently.
