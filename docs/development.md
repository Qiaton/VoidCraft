# VoidCraft Development Map

This document is a quick map for contributors who need to change VoidCraft without first reading the whole project.

VoidCraft is currently the NeoForge `1.21.11` line. Keep Minecraft `1.21.11`, NeoForge `21.11.42`, and Java 21 compatibility unless the maintainer approves a version change.

## Main Entrypoints

- `VoidCraft`: common registration for creative tabs, blocks, block items, block entities, capabilities, items, recipes, attachments, sounds, networking, data components, menus, worldgen, chunk tickets, entity drops, and loot tables.
- `VoidCraftClient`: client-only registration for screens, HUD, overlays, phase projection, block flashing, and client tick/render hooks.
- `ModNetworking`: custom payload registration and packet handlers. Keep packet ids and payload ids stable unless a wire-format change is intended.

## Common Change Routes

### Add or Change a Module

Start in `Item/custom/ModuleItem`.

- Shared item behavior lives in `ModuleItem`.
- Shared module stats live in `ModuleData`, `ModuleModifierData`, `ModuleModifierType`, and `ModuleStatHelper`.
- Concrete skill behavior lives in `ModuleType/*Module.java`.
- Watch storage and module slots use `PhaseWatch`, `TieredPhaseWatch`, and item container data.
- Cooldowns use `ModuleSkillClock`.

Validation:

```bash
./gradlew --offline compileJava
git diff --check
```

If the module changes recipes, lang, item models, or advancements, also run:

```bash
./gradlew checkResourceJson
```

### Add or Change a Network Packet

Start in `Network`.

- Payload records/classes define ids and stream codecs.
- `ModNetworking` controls registration and handlers.
- Client handlers should enqueue client work safely.
- Server handlers must validate the player, held item, slot, dimension, and block/entity target before changing state.

Validation:

```bash
./gradlew --offline build
git diff --check
```

Review packet registration when the payload shape or registration list changes.

### Add or Change Resources

Start in `src/main/resources`.

- Assets: `assets/void_craft`
- Lang: `assets/void_craft/lang`
- Item models: `assets/void_craft/models/item`
- Block models and blockstates: `assets/void_craft/models/block` and `assets/void_craft/blockstates`
- Recipes, advancements, loot tables, and worldgen data: `data/void_craft`
- Shaders and post effects: `assets/void_craft/shaders` and `assets/void_craft/post_effect`

Validation:

```bash
./gradlew checkResourceJson
./gradlew --offline build
git diff --check
```

### Add or Change GUI

Start in `Gui`.

- Menus hold server-side container state and slots.
- Screens hold client drawing and input.
- Watch module slots use `WatchModuleContainer` and `ModuleSlot`.
- Shared drawing helpers live in `GuiDraw` and `GuiStyle`.

When changing GUI behavior that calls module logic, explain the behavior reason in the pull request so it does not look like a visual-only change.

Validation:

```bash
./gradlew --offline compileJava
git diff --check
```

### Add or Change Rendering

Start in `ClientCustom`, `Effect`, and shader resources.

- Void/phase post-processing lives under `ClientCustom/Void`.
- Client turret visuals live under `ClientCustom/Turret`.
- Beam, ring, trail, and black hole effect state/renderers live under `Effect`.
- Shader JSON and GLSL live under `src/main/resources/assets/void_craft/shaders`.

Validation:

```bash
./gradlew --offline build
./gradlew checkResourceJson
git diff --check
```

Manual in-game checks are recommended for shader, particle, HUD, and overlay changes.

### Add or Change a Mixin

Prefer NeoForge events, public APIs, existing hooks, or a small local helper first. Add or change a mixin only when there is no reasonable API path.

If a mixin is needed:

- Keep the target narrow.
- Update `src/main/resources/void_craft.mixins.json`.
- Check refmap packaging with a full build.
- Explain why an API/event path was not enough.

Validation:

```bash
./gradlew --offline build
git diff --check
```

## Risk Checklist

Use this checklist before opening a pull request:

- Public docs, build files, or release metadata changed: `./gradlew checkOpenSourceReady` passes.
- Networking changed: payload ids, codec, side, validation, and registration were reviewed.
- Data storage changed: old data component values still read safely.
- Recipe or resource changed: all JSON files pass `./gradlew checkResourceJson`.
- Mixin changed: full build passes and the target remains narrow.
- Module cooldown changed: active burst modules use the run-cooldown flow; instant modules may use direct cooldown.
