# Look up game and mod APIs

Run [discover-mods.js](../scripts/discover-mods.js) to list installed mods. Pass `args: {modId: "minecraft"}` for the game version and loader, or a mod ID for its version and JAR paths. Choose the reference for the object your script calls.

## JsMacrosCE helpers and events

Download the devkit ZIP for the installed CE build from its GitHub release. The builds used by MCP 0.5.1 both report `2.0.0` in mod metadata. Use the CE JAR filename or its download record to identify the build.

| CE build | Where to look after extracting the devkit |
| --- | --- |
| [2.0.0-beta.6](https://github.com/JsMacrosCE/JsMacros/releases/tag/v2.0.0-beta.6) | Choose the ZIP for the Minecraft version, then open `typescript/headers/`. |
| [2.0.0-dev-0cff1a8](https://github.com/JsMacrosCE/JsMacros/releases/tag/v2.0.0-dev-0cff1a8) | The single ZIP contains `<Minecraft version>/typescript/headers/`. Use `26.1.2/` for the 26.1 group. |

For example, to look up `World.getBlock`, run this in the selected headers directory and follow the return type to its helper declaration.

```sh
rg -n 'function getBlock\(' -g 'JsMacros*.d.ts'
```

## Raw Minecraft and installed mods

For a raw Minecraft object returned by `getRaw()` or `Client.getMinecraft()`, use mappings for the running game version. NeoForge and Minecraft 26.1+ expose Mojang names. On 1.21.x Fabric, match the declaring class and parameter types to the intermediary name. [Example mapping for Minecraft 1.21.8](https://mappings.dev/1.21.8/net/minecraft/client/Minecraft.html)

For another mod, use its versioned API documentation or inspect the JAR returned by discovery. `jar tf mod.jar` lists classes and `javap -classpath mod.jar -public package.ClassName` shows callable signatures. Consult the matching source when thread requirements or cleanup behavior matter.
