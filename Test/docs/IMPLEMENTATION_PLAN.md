# ZaladrionClient implementation plan

## 1. Project architecture and folder structure

The client will stay organized around a Fabric mod entrypoint and a modular runtime layer:

- ZaladrionClient/java/dev/zaladrion
  - core/: shared bootstrap and lifecycle services
  - command/: chat and console commands
  - config/: JSON-backed profiles and persistence
  - event/: event bus and event payloads
  - gui/: Minecraft screens, panels, and UI state
  - module/: module registry, category model, and feature modules
  - module/setting/: settings primitives such as booleans, ints, and strings
  - networking/: local protocol server for companion tooling
  - service/: lifecycle services such as the protocol host
  - util/: helpers for rendering, text, and config parsing

This structure keeps the backend source of truth in one place while letting new modules and GUI panels be added without touching unrelated code.

## 2. Dependencies and libraries

- Fabric Loader 0.18.1
- Fabric API 0.141.4+1.21.11
- Minecraft 1.21.11
- Java 21
- Gson for JSON persistence
- JUnit 5 for regression tests

The goal is to use Fabric and the existing Minecraft client APIs directly rather than introducing unstable custom hooks.

## 3. GUI implementation strategy

The GUI will be implemented as a Minecraft Screen that opens on Right Shift. The layout will resemble the ImguiMenu reference with:

- a left sidebar of sections
- a middle module list
- a right-hand details panel
- a top search bar for filtering
- a compact, translucent styling system for a polished look

The implementation will focus on layout, interaction, and module usability first, then expand into richer rendering and animations as the build matures.

## 4. Integration strategy for Meteor Client's API

Meteor-like architecture will be mirrored through:

- Module classes with enable/disable lifecycle hooks
- Event-based updates through the existing event bus
- Settings objects for toggleable and numeric options
- Category-driven module organization
- Command registration for future command shortcuts

The client will avoid invasive or unstable hooks and will only use the safe subset of architecture that fits a Fabric-compatible mod.

## 5. Feature implementation order

1. Bootstrap and lifecycle services
2. Module registry and category model
3. Settings system and config persistence
4. Right Shift GUI screen and module list
5. Selected visual and utility modules
6. Local protocol and companion UI hooks
7. Polish, testing, and packaging

## 6. Testing and debugging strategy

- Add regression tests for command handling and mixin compatibility
- Rebuild after each major GUI or module layer change
- Verify that the jar is generated successfully
- Test the UI by launching Fabric with the build output in the mods folder

## 7. Final build process

1. Run Gradle build
2. Verify the generated jar
3. Rename or package it as ZaladrionClient1.21.11.jar
4. Place the jar in a Fabric 1.21.11 mods folder and launch Minecraft
