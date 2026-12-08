package dev.framelen;

import dev.framelen.gui.ClickGuiScreen;
import dev.framelen.hud.Watermark;
import dev.framelen.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class FrameLenClient implements ClientModInitializer {
    public static final ModuleManager MODULES = new ModuleManager();
    private static KeyBinding clickGuiKey;

    @Override
    public void onInitializeClient() {
        MODULES.registerDefaults();
        Watermark.register();

        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.framelen.clickgui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.wasPressed()) {
                MinecraftClient.getInstance().setScreen(new ClickGuiScreen());
            }
            MODULES.tick(client);
        });
    }
}
