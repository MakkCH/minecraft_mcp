// Pass args.modId to inspect one mod's metadata and local JAR paths.
const modId = mcp.args.modId ?? null;
const fabric = Client.getModLoader() === 'Fabric';
const version = m => String(fabric ? m.getVersion() : m.getRaw().getVersion());
if (modId === null) {
  console.log(Java.from(Client.getLoadedMods()).map(m => ({
    id: String(m.getId()), name: String(m.getName()), version: version(m)
  })));
} else {
  const info = Client.getMod(modId);
  if (!info) throw new Error('Mod not installed: ' + modId);
  const result = {id: String(info.getId()), version: version(info), loader: fabric ? 'Fabric' : 'NeoForge', description: String(info.getDescription())};
  if (modId === 'minecraft') {
    const target = ['26.1', '26.1.1'].includes(result.version) ? '26.1.2' : result.version;
    const ce = Client.getMod('jsmacrosce');
    const ceMinor = ce ? version(ce).match(/^(\d+\.\d+)\.\d+/)?.[1] : undefined;
    result.apiReference = `https://jsmacrosce.com/${ceMinor ?? '2.3'}.0/${target}/index.md`;
  }
  if (fabric) {
    const container = Java.type('net.fabricmc.loader.api.FabricLoader').getInstance().getModContainer(modId).get();
    result.paths = Java.from(container.getOrigin().getPaths()).map(String);
    result.links = Object.fromEntries(Java.from(container.getMetadata().getContact().asMap().entrySet().toArray())
      .map(e => [String(e.getKey()), String(e.getValue())]));
  } else {
    result.paths = [String(info.getRaw().getOwningFile().getFile().getFilePath())];
  }
  console.log(result);
}
