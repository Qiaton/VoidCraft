# Maintenance Roadmap

This file records non-urgent cleanup targets. Do not bundle these with gameplay fixes unless the cleanup is required for the fix.

## Package Name

- Keep `com.example.voidcraft` for the first open-source pass.
- Rename packages only in a dedicated migration commit.
- After renaming, verify mixin targets, generated metadata, access transformers, and saved data references.

## Networking

- Keep payload registration stable unless the wire format changes.
- When adding a packet, add explicit side and target validation.
- Document any compatibility break in `CHANGELOG.md`.

## Large Classes

Use `./gradlew reportSourceHotspots` to find candidates before planning refactors.

Preferred order:

- Split behavior helpers out of oversized module classes.
- Split rendering state from rendering draw code.
- Keep public registry names and translation keys stable.

## Rendering

- Keep shader changes isolated from gameplay behavior.
- Test shader-pack compatibility and vanilla rendering separately.
- Capture screenshots or clips for visual pull requests when possible.

## Public Project Files

- Keep issue templates, support docs, release notes, and third-party notices aligned with the actual version line.
- Do not publish local machine paths, generated caches, dev run folders, or private modpack exports.
