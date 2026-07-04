# Zaladrion Local Protocol

Initial protocol version: `1`

The Fabric mod is the authoritative backend. Companion clients should connect to the local IPC service and treat responses from the mod as the source of truth.

## HTTP IPC Endpoints

- `GET /health`
  - Returns backend status, mod id, display name, and protocol version.
- `GET /state`
  - Returns the active profile and complete module/settings snapshot.
- `POST /modules/toggle`
  - Body: `{ "module": "Module Name", "enabled": true }`
  - If `enabled` is omitted, the backend toggles the module.
- `POST /config/save`
  - Persists the current runtime state to the active profile.
- `POST /config/reload`
  - Reloads the active profile from disk and returns the resulting state.

Future versions should add WebSocket push updates, request ids, schema validation, and compatibility negotiation while keeping these basic commands stable.
