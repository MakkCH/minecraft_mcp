package minecraft.mcp;

import net.fabricmc.api.ClientModInitializer;
//? if >=26.1 {
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
//?} else {
/*import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
*///?}
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;

public final class FabricClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        var loader = FabricLoader.getInstance();
        var client = new MinecraftMcpClient(loader.getConfigDir(), loader.getModContainer("minecraft_mcp")
            .orElseThrow().getMetadata().getVersion().getFriendlyString());
        //? if >=26.1 {
        var key = KeyMappingHelper.registerKeyMapping(ClientPlatform.settingsKey());
        //?} else {
        /*var key = KeyBindingHelper.registerKeyBinding(ClientPlatform.settingsKey());
        *///?}
        ClientLifecycleEvents.CLIENT_STARTED.register(mc -> client.start());
        ClientLifecycleEvents.CLIENT_STOPPING.register(mc -> client.close());
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> client.stopAll());
        ClientTickEvents.END_CLIENT_TICK.register(mc -> client.tick(key.consumeClick()));
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) -> client.registerCommands(dispatcher));
    }
}
