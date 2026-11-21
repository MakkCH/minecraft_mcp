package minecraft.mcp;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.function.Consumer;

final class ClientPlatform {
    static KeyMapping settingsKey() {
        //? if >=1.21.9 {
        return new KeyMapping("key.minecraft_mcp.settings", InputConstants.KEY_F8, KeyMapping.Category.MISC);
        //?} else {
        /*return new KeyMapping("key.minecraft_mcp.settings", InputConstants.KEY_F8, KeyMapping.CATEGORY_MISC);
        *///?}
    }
    //? if >=26.2 {
    static Screen screen() { return Minecraft.getInstance().gui.screen(); }
    static void setScreen(Screen screen) { Minecraft.getInstance().gui.setScreen(screen); }
    //?} else {
    /*static Screen screen() { return Minecraft.getInstance().screen; }
    static void setScreen(Screen screen) { Minecraft.getInstance().setScreen(screen); }
    *///?}
    static void chat(Component text) {
        //? if >=26.2 {
        Minecraft.getInstance().gui.hud.getChat().addClientSystemMessage(text);
        //?} else if >=26.1 {
        /*Minecraft.getInstance().gui.getChat().addClientSystemMessage(text);
        *///?} else {
        /*Minecraft.getInstance().gui.getChat().addMessage(text);
        *///?}
    }
    static void capture(Consumer<NativeImage> callback) {
        //? if >=26.2 {
        Screenshot.takeScreenshot(Minecraft.getInstance().gameRenderer.mainRenderTarget(), callback);
        //?} else {
        /*Screenshot.takeScreenshot(Minecraft.getInstance().getMainRenderTarget(), callback);
        *///?}
    }
}
