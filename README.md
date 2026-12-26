# Bad Realms

Bad Realms is a client-side Minecraft mod that disables Minecraft Realms and gives players control over chat signing and related safety indicators.

## Features

- Blocks Realms screens, background checks, API requests, pings, uploads, and downloads.
- Offers `ALWAYS`, `NEVER`, `PROMPT`, and `ON_DEMAND` chat-signing modes, with per-server preferences.
- Shows server safety indicators and suppresses selected signing warnings and notices.
- Provides a Bad Realms submenu in Chat Settings and leaves the Multiplayer screen unchanged.
- Disables telemetry, with an option to remove its button from the Options screen.
- Includes a global setting to enable or disable Bad Realms features.

## Signing and server status

Open Options → Chat Settings → Bad Realms to change the global settings. The default signing mode is NEVER.
Open Per-server signing to cycle a server between Default, ALWAYS, NEVER, PROMPT and ON_DEMAND. Default follows future global changes.
Settings live in `config/badrealms.toml` and `config/badrealms-server-preferences.json`.

| Mode | Chat and signed command arguments |
| --- | --- |
| NEVER | Send unsigned. Servers requiring signatures may reject these messages. |
| ALWAYS | Use the normal Minecraft signing session when available. |
| ON_DEMAND | Use the signing session only when the server enforces secure chat. |
| PROMPT | Stay unsigned until you accept a prompt on a server that requires signing. The choice is saved for that server. |

The chat status reports the server's own No Chat Reports claim. A server can misrepresent its behavior.
The status remains unknown until a successful ping. With `demandOnServer` enabled, joining requires a current positive claim.
For a new address, add it to the server list and wait for the ping before joining.

## Compatibility

- Minecraft Java Edition 26.1.2
- NeoForge 26.1.2.71 or newer
- Client-side only

## Building

Use Java 25 and run:

```powershell
.\gradlew.bat build
```

The build runs `verifyBadRealms` to check signing modes, status claims, translation placeholders, the entry point and all configured mixin classes in the JAR.

## License

Bad Realms is licensed under WTFPL Version 2. See `LICENSE`.
