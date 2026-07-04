# Zaladrion Architecture

Zaladrion is organized around a Fabric backend that owns runtime state and companion clients that manage that state through a local protocol.

## Current Backend Foundation

- `dev.zaladrion.Zaladrion` initializes lifecycle services.
- `ModuleManager` owns module registration, lookup, keybind toggling, and ticking.
- `ConfigManager` persists the default profile as JSON under `.minecraft/zaladrion/profiles/default.json`.
- `LocalIpcServer` exposes localhost JSON endpoints for health, state, module toggling, and config save/reload.

## Direction

The next backend steps are:

- Replace static managers with explicit services once the current behavior is stable.
- Add typed setting variants for enums, strings, colors, keybinds, and decimals.
- Add config migrations and multi-profile switching.
- Upgrade IPC from snapshot HTTP to WebSocket state events.
- Add tests around config serialization and protocol responses.

The desktop and web clients should consume the protocol instead of duplicating module/config logic.
