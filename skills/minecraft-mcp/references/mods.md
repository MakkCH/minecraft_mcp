# Look up game and mod APIs

## JsMacrosCE helpers and events

Run [discover-mods.js](../scripts/discover-mods.js) with `args: {modId: "minecraft"}` and open `apiReference`. It selects the running game version (using `26.1.2` for the 26.1 group) and the installed JsMacrosCE minor line. The reference is `https://jsmacrosce.com/2.3.0/<Minecraft>/index.md` for 2.3.x and uses `2.2.0` for 2.2.x.

Follow the Markdown links to the library, event or helper you need. For example, [World on 26.1.2](https://jsmacrosce.com/2.3.0/26.1.2/libraries/com/jsmacrosce/jsmacros/client/api/library/impl/FWorld.md) lists the overloads of `getBlock` and links to its return type. The [2.3.0 release devkit](https://github.com/JsMacrosCE/JsMacros/releases/tag/v2.3.0) includes the same pages under `vitepress/2.3.0/<Minecraft>/` for offline lookup.

## Raw Minecraft and installed mods

For a raw Minecraft object returned by `getRaw()` or `Client.getMinecraft()`, use mappings for the running game version. NeoForge and Minecraft 26.1+ expose Mojang names. On 1.21.x Fabric, match the declaring class and parameter types to the intermediary name. [Example mapping for Minecraft 1.21.8](https://mappings.dev/1.21.8/net/minecraft/client/Minecraft.html)

For another mod, pass its ID to discover-mods.js for its version and JAR path. Use its API documentation or inspect the installed JAR. `jar tf mod.jar` lists classes and `javap -classpath mod.jar -public package.ClassName` shows callable signatures. Consult the matching source when thread requirements or cleanup behavior matter.
