package minecraft.mcp;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.GameShuttingDownEvent;

@Mod(value = "minecraft_mcp", dist = Dist.CLIENT)
public final class NeoForgeClient {
    public NeoForgeClient(IEventBus modBus, ModContainer container) {
        var client = new MinecraftMcpClient(FMLPaths.CONFIGDIR.get(), container.getModInfo().getVersion().toString());
        var key = ClientPlatform.settingsKey();
        modBus.addListener((RegisterKeyMappingsEvent event) -> event.register(key));
        container.registerExtensionPoint(IConfigScreenFactory.class, (mc, parent) -> new SettingsScreen(parent, client));
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> client.tick(key.consumeClick()));
        NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> client.stopAll());
        NeoForge.EVENT_BUS.addListener((RegisterClientCommandsEvent event) -> client.registerCommands(event.getDispatcher()));
        NeoForge.EVENT_BUS.addListener((GameShuttingDownEvent event) -> client.close());
        modBus.addListener((net.neoforged.fml.event.lifecycle.FMLClientSetupEvent event) -> event.enqueueWork(client::start));
    }
}
